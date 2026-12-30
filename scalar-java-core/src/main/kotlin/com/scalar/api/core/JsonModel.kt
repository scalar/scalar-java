package com.scalar.api.core

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.scalar.api.errors.ScalarInvalidDataException
import java.util.Collections

/**
 * The supertype of every generated model and union: the once-only validation guard and value
 * equality over the class's own fields.
 */
abstract class JsonShape internal constructor() {

    /**
     * The values [equals] and [hashCode] compare, in declaration order.
     *
     * The [Unit] parameter keeps this clear of every generated member: a model's property accessors
     * and a union's variant accessors take no arguments, so one named `jsonModelFields` keeps its
     * name instead of clashing with this.
     */
    @JvmSynthetic internal abstract fun jsonModelFields(unit: Unit): Array<out Any?>

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws ScalarInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    abstract fun validate(): JsonShape

    private var validated: Boolean = false

    /** Runs [checks] the first time it is called, and does nothing on every later call. */
    @JvmSynthetic
    internal fun validateOnce(checks: () -> Unit) {
        if (validated) {
            return
        }
        checks()
        validated = true
    }

    /** Returns whether [validate] succeeds, without throwing. */
    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: ScalarInvalidDataException) {
            false
        }

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is JsonShape &&
                other.javaClass == javaClass &&
                jsonModelFields(Unit).contentEquals(other.jsonModelFields(Unit)))

    private val hashCode: Int by lazy { jsonModelFields(Unit).contentHashCode() }

    override fun hashCode(): Int = hashCode
}

/**
 * The supertype of every generated JSON object model, adding the properties the API sent that the
 * model does not declare. Its [jsonModelFields] end with those properties.
 */
abstract class JsonModel
internal constructor(
    @get:JvmSynthetic internal val additionalProperties: MutableMap<String, JsonValue>,
) : JsonShape() {

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    /** Returns the properties the API sent that this model does not declare. */
    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)
}

/**
 * The supertype of every generated model's builder, holding the additional-properties methods each
 * one would otherwise repeat.
 *
 * Generic in the concrete builder so each method returns it. The methods are `open` because every
 * generated `Builder` overrides them to declare its own type as the return type: `B` erases to
 * [JsonModelBuilder], and the override keeps the descriptor a Java caller compiled against.
 */
abstract class JsonModelBuilder<B : JsonModelBuilder<B>> internal constructor() {

    @get:JvmSynthetic
    @set:JvmSynthetic
    internal var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

    @Suppress("UNCHECKED_CAST") private fun self(): B = this as B

    open fun additionalProperties(additionalProperties: Map<String, JsonValue>): B {
        this.additionalProperties.clear()
        return putAllAdditionalProperties(additionalProperties)
    }

    open fun putAdditionalProperty(key: String, value: JsonValue): B {
        additionalProperties.put(key, value)
        return self()
    }

    open fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>): B {
        this.additionalProperties.putAll(additionalProperties)
        return self()
    }

    open fun removeAdditionalProperty(key: String): B {
        additionalProperties.remove(key)
        return self()
    }

    open fun removeAllAdditionalProperties(keys: Set<String>): B {
        keys.forEach(::removeAdditionalProperty)
        return self()
    }
}
