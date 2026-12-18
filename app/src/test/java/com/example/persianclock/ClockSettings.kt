package com.example.persianclock

import android.content.Context

data class ClockSettings(
    val template: Int = 0,               // 0 کلاسیک، 1 مینیمال، 2 تاریخ‌محور
    val autoColors: Boolean = true,      // رنگ‌ها مطابق تم روشن/تاریک سیستم
    val bgColor: Int = 0xFF6750A4.toInt(),
    val textColor: Int = 0xFFFFFFFF.toInt(),
    val bgAlpha: Int = 235,              // 0..255
    val font: String = "vazir",
    val dateFormat: Int = PersianFormat.FMT_MEDIUM,
    val use24h: Boolean = true,
    val notification: Boolean = false,
    val statusIcon: Boolean = false
)

class SettingsStore(context: Context) {
    private val p = context.applicationContext.getSharedPreferences("clock_settings", Context.MODE_PRIVATE)
    private val d = ClockSettings()

    fun load() = ClockSettings(
        template = p.getInt("template", d.template),
        autoColors = p.getBoolean("autoColors", d.autoColors),
        bgColor = p.getInt("bgColor", d.bgColor),
        textColor = p.getInt("textColor", d.textColor),
        bgAlpha = p.getInt("bgAlpha", d.bgAlpha),
        font = p.getString("font", d.font) ?: d.font,
        dateFormat = p.getInt("dateFormat", d.dateFormat),
        use24h = p.getBoolean("use24h", d.use24h),
        notification = p.getBoolean("notification", d.notification),
        statusIcon = p.getBoolean("statusIcon", d.statusIcon)
    )

    fun save(s: ClockSettings) {
        p.edit()
            .putInt("template", s.template)
            .putBoolean("autoColors", s.autoColors)
            .putInt("bgColor", s.bgColor)
            .putInt("textColor", s.textColor)
            .putInt("bgAlpha", s.bgAlpha)
            .putString("font", s.font)
            .putInt("dateFormat", s.dateFormat)
            .putBoolean("use24h", s.use24h)
            .putBoolean("notification", s.notification)
            .putBoolean("statusIcon", s.statusIcon)
            .apply()
    }
}
