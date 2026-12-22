
package com.example.myapp

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build

data class BoosterCapabilities(
    val manufacturer: String,
    val model: String,
    val androidVersion: Int,
    val batteryTemperature: Float?,
    val supportsVpn: Boolean,
    val supportsDoNotDisturb: Boolean
)

object BoosterDevice {

    fun detect(context: Context): BoosterCapabilities {

        val batteryIntent = context.registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        )

        val rawTemperature = batteryIntent?.getIntExtra(
            BatteryManager.EXTRA_TEMPERATURE,
            Int.MIN_VALUE
        ) ?: Int.MIN_VALUE

        val temperature = if (rawTemperature != Int.MIN_VALUE) {
            rawTemperature / 10f
        } else {
            null
        }

        return BoosterCapabilities(
            manufacturer = Build.MANUFACTURER.orEmpty(),
            model = Build.MODEL.orEmpty(),
            androidVersion = Build.VERSION.SDK_INT,
            batteryTemperature = temperature,
            supportsVpn = Build.VERSION.SDK_INT >= 24,
            supportsDoNotDisturb = Build.VERSION.SDK_INT >= 23
        )
    }
}

