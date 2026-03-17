package com.rezende.startApp.util

import com.bumptech.glide.load.Key
import com.bumptech.glide.signature.ObjectKey
import java.text.NumberFormat
import java.util.Locale

class ExtensionFunctions {
    companion object {

        fun String.getCacheSignatureForImageUrl(): Key {
            var path = this
            if (path.contains("?")) { // Remove any query params
                path = path.substring(0, path.indexOf("?"))
            }
            return ObjectKey(path)
        }

        fun Double?.formatDoubleDecimal(): String {
            return String.format(Locale.getDefault(), "%.1f", this ?: 0)
        }

        fun Int?.formatIntDecimal(): String {
            return NumberFormat.getNumberInstance(Locale.getDefault()).format(this)
        }

        fun Int?.normalizeValue(min: Int = 0, max: Int = 50): Float {
            if (this == null) return 0f
            return ((this - min).toFloat() / (max - min).toFloat()).coerceIn(0f, 1f)
        }
    }
}