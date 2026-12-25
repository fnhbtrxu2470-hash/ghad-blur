package com.ghad.blur

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView

class BlurService : Service() {
    companion object { var running = false }
    private var badge: TextView? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(
            NotificationChannel("blur", "الحماية", NotificationManager.IMPORTANCE_LOW))
        val note = Notification.Builder(this, "blur")
            .setContentTitle("الحماية تعمل")
            .setSmallIcon(android.R.drawable.ic_lock_lock)
            .build()
        if (Build.VERSION.SDK_INT >= 34)
            startForeground(1, note, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
        else startForeground(1, note)

        if (badge == null) {
            val view = TextView(this).apply {
                text = "الحماية تعمل"
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.rgb(0, 110, 80))
                setPadding(24, 8, 24, 8)
            }
            val params = WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
                PixelFormat.TRANSLUCENT
            ).apply { gravity = Gravity.TOP or Gravity.END; y = 80; alpha = 0.8f }
            getSystemService(WindowManager::class.java).addView(view, params)
            badge = view
        }
        running = true
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        badge?.let { getSystemService(WindowManager::class.java).removeView(it) }
        badge = null
        running = false
        super.onDestroy()
    }
}
