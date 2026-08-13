package com.aurora.services.data.utils

import android.net.Uri
import androidx.core.net.toFile

object Util {

    fun getPackageNameFromUri(uri: Uri): String {
        return uri.toFile().name
    }
}
