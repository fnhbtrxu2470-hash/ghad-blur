package com.ghad.blur

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("settings", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= 33)
            requestPermissions(arrayOf("android.permission.POST_NOTIFICATIONS"), 1)
    }

    override fun onResume() {
        super.onResume()
        show()
    }

    private fun show() {
        val gender = prefs.getString("gender", null)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            fitsSystemWindows = true
            setPadding(64, 64, 64, 64)
        }
        fun text(s: String) = root.addView(TextView(this).apply {
            text = s; textSize = 22f; gravity = Gravity.CENTER; setPadding(0, 0, 0, 48)
        })
        fun button(s: String, action: () -> Unit) = root.addView(Button(this).apply {
            text = s; textSize = 20f; setOnClickListener { action() }
        })

        if (gender == null) {
            text("مرحباً بك\nهل أنت:")
            button("رجل") { confirm("male", "رجل", "النساء") }
            button("امرأة") { confirm("female", "امرأة", "الرجال") }
        } else {
            val target = if (gender == "male") "النساء" else "الرجال"
            text("سيتم تضبيب صور $target")
            text(if (BlurService.running) "الحماية تعمل" else "الحماية متوقفة")
            button(if (BlurService.running) "إيقاف" else "تشغيل") { toggle() }
            button("تغيير الاختيار") {
                stopService(Intent(this, BlurService::class.java))
                BlurService.running = false
                prefs.edit().remove("gender").apply()
                show()
            }
        }
        setContentView(root)
    }

    private fun confirm(value: String, name: String, target: String) {
        AlertDialog.Builder(this)
            .setMessage("اخترت: $name\nسيتم تضبيب صور $target. هل هذا صحيح؟")
            .setPositiveButton("نعم") { _, _ ->
                prefs.edit().putString("gender", value).apply()
                show()
            }
            .setNegativeButton("رجوع", null)
            .show()
    }

    private fun toggle() {
        val service = Intent(this, BlurService::class.java)
        if (BlurService.running) {
            stopService(service)
            BlurService.running = false
        } else if (!Settings.canDrawOverlays(this)) {
            startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")))
            return
        } else {
            startForegroundService(service)
            BlurService.running = true
        }
        show()
    }
}
