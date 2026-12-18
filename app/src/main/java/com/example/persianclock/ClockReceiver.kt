package com.example.persianclock

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** آلارم دقیقه‌ای + رویدادهای سیستم (بوت، تغییر ساعت/منطقه زمانی/تاریخ، آپدیت برنامه). */
class ClockReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED, Intent.ACTION_MY_PACKAGE_REPLACED ->
                NotificationController.sync(context)
        }
        WidgetUpdater.updateAll(context)
        WidgetUpdater.scheduleNext(context)
    }
}
