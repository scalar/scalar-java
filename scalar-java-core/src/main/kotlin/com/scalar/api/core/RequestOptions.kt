package com.scalar.api.core

import java.time.Duration

class RequestOptions
private constructor(val responseValidation: Boolean?, val timeout: Timeout?, val maxRetries: Int?) {

    companion object {

        private val NONE = builder().build()

        @JvmStatic fun none() = NONE

        @JvmSynthetic
        internal fun from(clientOptions: ClientOptions): RequestOptions =
            RequestOptions(
                responseValidation = clientOptions.responseValidation,
                timeout = clientOptions.timeout,
                // Only a retry count the caller set on the client is carried, never the client's
                // default, so an operation's own configured count still fills in beneath it.
                maxRetries = clientOptions.explicitMaxRetries(),
            )

        @JvmStatic fun builder() = Builder()
    }

    fun applyDefaults(options: RequestOptions): RequestOptions =
        RequestOptions(
            responseValidation = responseValidation ?: options.responseValidation,
            timeout =
                if (options.timeout != null && timeout != null) timeout.assign(options.timeout)
                else timeout ?: options.timeout,
            maxRetries = maxRetries ?: options.maxRetries,
        )

    class Builder internal constructor() {

        private var responseValidation: Boolean? = null
        private var timeout: Timeout? = null
        private var maxRetries: Int? = null

        /**
         * Whether to call `validate` on the response before returning it.
         *
         * Setting this to `true` is _not_ forwards compatible with new types from the API for
         * existing fields.
         *
         * Defaults to false, which means the shape of the response will not be validated upfront.
         * Instead, validation will only occur for the parts of the response that are accessed.
         */
        fun responseValidation(responseValidation: Boolean) = apply {
            this.responseValidation = responseValidation
        }

        fun timeout(timeout: Timeout) = apply { this.timeout = timeout }

        fun timeout(timeout: Duration) = timeout(Timeout.builder().request(timeout).build())

        /**
         * The maximum number of times to retry this request, in place of the client's `maxRetries`.
         *
         * Defaults to the client's setting, or to the operation's own default when the client's was
         * never set.
         *
         * @throws IllegalArgumentException if [maxRetries] is negative.
         */
        fun maxRetries(maxRetries: Int) = apply {
            // Rejected rather than read as zero: a negative count is a caller's mistake, and the
            // retry loop would otherwise turn it into "never retry" without saying so.
            require(maxRetries >= 0) { "maxRetries must not be negative, but was $maxRetries" }
            this.maxRetries = maxRetries
        }

        fun build(): RequestOptions = RequestOptions(responseValidation, timeout, maxRetries)
    }
}
