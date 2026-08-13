package com.aurora.services.data.utils.extensions

import android.app.Service
import android.app.admin.DevicePolicyManager
import android.content.Context

fun Context.isDeviceOwner(packageName: String): Boolean {
    val manager = getSystemService(Service.DEVICE_POLICY_SERVICE) as DevicePolicyManager
    return manager.isDeviceOwnerApp(packageName)
}
