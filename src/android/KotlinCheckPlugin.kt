package com.outsystems.kotlincheck

import org.apache.cordova.CallbackContext
import org.apache.cordova.CordovaPlugin
import org.json.JSONArray
import org.json.JSONObject

class KotlinCheckPlugin : CordovaPlugin() {
    override fun execute(
        action: String,
        args: JSONArray,
        callbackContext: CallbackContext
    ): Boolean {
        return when (action) {
            "ping" -> {
                val result = JSONObject()
                result.put("ok", true)
                result.put("message", kotlinMessage())
                result.put("language", "kotlin")

                callbackContext.success(result)
                true
            }
            else -> false
        }
    }

    private fun kotlinMessage(): String {
        return "Kotlin is working"
    }
}
