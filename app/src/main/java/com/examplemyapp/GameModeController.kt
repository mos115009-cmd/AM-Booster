package com.example.myapp

import android.app.Activity
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings

enum class GameModeLevel(val value: Int) {
    GAME(25),
    PERFORMANCE(60),
    BEAST(100)
}

class GameModeController(private val context: Context) {

    fun openDoNotDisturbSettings() {
        val intent = Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }

    fun hasDoNotDisturbPermission(): Boolean {
        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        return Build.VERSION.SDK_INT < Build.VERSION_CODES.M ||
            manager.isNotificationPolicyAccessGranted
    }

    fun setDoNotDisturb(enabled: Boolean): Boolean {
        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return false
        if (!manager.isNotificationPolicyAccessGranted) return false

        manager.setInterruptionFilter(
            if (enabled) NotificationManager.INTERRUPTION_FILTER_PRIORITY
            else NotificationManager.INTERRUPTION_FILTER_ALL
        )
        return true
    }

    fun openGame(gamePackage: String): Boolean {
        val launchIntent = context.packageManager.getLaunchIntentForPackage(gamePackage)
            ?: return false

        launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(launchIntent)
        return true
    }

    fun getAndroidVersion(): String = Build.VERSION.RELEASE ?: "Unknown"

    fun getDeviceName(): String =
        "${Build.MANUFACTURER} ${Build.MODEL}"
}

