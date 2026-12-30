@file:JvmName("StringHandler")

package com.scalar.api.core.handlers

import com.scalar.api.core.http.HttpResponse
import com.scalar.api.core.http.HttpResponse.Handler
import com.scalar.api.core.http.boundedBody
import com.scalar.api.core.isTimeout
import com.scalar.api.errors.ScalarTimeoutException
import java.io.IOException

@JvmSynthetic internal fun stringHandler(): Handler<String> = StringHandlerInternal

private object StringHandlerInternal : Handler<String> {
    override fun handle(response: HttpResponse): String =
        try {
            // Bounded, since the whole body is held as one string.
            response.boundedBody().readBytes().toString(Charsets.UTF_8)
        } catch (e: IOException) {
            // A timeout while the body is read is the request's: the whole-call timeout covers
            // reading the body too. Any other read failure goes on as it is.
            if (isTimeout(e)) throw ScalarTimeoutException("Request timed out", e)
            throw e
        }
}
