package com.gift.weatherwidget

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.IBinder
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.view.animation.OvershootInterpolator
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class GiftOverlayService : Service() {

    companion object {
        private const val CHANNEL_ID = "gift_overlay_channel"
        private const val NOTIF_ID = 2026
    }

    private lateinit var windowManager: WindowManager
    private var rootView: FrameLayout? = null
    private var layoutParams: WindowManager.LayoutParams? = null

    private val loveText = "спасибо тебе за все что ты мне дала всю эту любовь тепло заботу внимание ласку нежность и многа многа многа я тебя очень сильно люблю и я хочу чтобы мы с тобою стали мужем и женой чтобы ты была счастлива со мною мне с тобой очень комфортно быть вместе как инь и янь я познакомлю обязательно с моими родителями когда я приеду к тебе я буду тебя защищать как зеницу ока я очень тобой дорожу очень тебя люблю лучше тебя просто никого нет ты одна на этом свете я люблю тебя одну ты единственная на свете самая милая и заботливая я буду тебя любить как с рождение увидеть солнце будь сомною всегда на веки люблю тебя мое сокровище 🥹🥹❤️‍🔥🎀💋❤️❤️‍🔥🎀❤️‍🔥🎀❤️‍🔥🎀❤️‍🔥"

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        startForeground(NOTIF_ID, createNotification())
        showFloatingButton()
    }

    override fun onDestroy() {
        super.onDestroy()
        rootView?.let {
            try {
                windowManager.removeView(it)
            } catch (_: Exception) {}
        }
        rootView = null
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun dpToPx(dp: Int): Int =
        TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            dp.toFloat(),
            resources.displayMetrics
        ).toInt()

    private fun showFloatingButton() {
        val root = FrameLayout(this)

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dpToPx(22), dpToPx(16), dpToPx(22), dpToPx(16))
            background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = dpToPx(28).toFloat()
                setColor(Color.parseColor("#FFF0F5"))
                setStroke(dpToPx(2), Color.parseColor("#D81B60"))
            }
            elevation = dpToPx(12).toFloat()
        }

        val urgentTv = TextView(this).apply {
            text = "Нажми это срочно 🥺"
            setTextColor(Color.parseColor("#C2185B"))
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, dpToPx(10))
        }

        val btn = TextView(this).apply {
            text = "🥹 Нажми меня 🥹"
            setTextColor(Color.WHITE)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(dpToPx(24), dpToPx(12), dpToPx(24), dpToPx(12))
            background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = 999f
                setColor(Color.parseColor("#D81B60"))
            }
            setOnClickListener { showHeartMessage() }
        }

        card.addView(urgentTv)
        card.addView(btn)
        root.addView(card)

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.CENTER
        }

        rootView = root
        layoutParams = params

        root.scaleX = 0.3f
        root.scaleY = 0.3f
        root.alpha = 0f
        try {
            windowManager.addView(root, params)
            root.animate()
                .scaleX(1f)
                .scaleY(1f)
                .alpha(1f)
                .setDuration(450L)
                .setInterpolator(OvershootInterpolator(1.4f))
                .start()
        } catch (_: Exception) {}
    }

    private fun showHeartMessage() {
        val root = rootView ?: return
        val params = layoutParams ?: return
        root.removeAllViews()

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dpToPx(22), dpToPx(20), dpToPx(22), dpToPx(18))
            background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = dpToPx(32).toFloat()
                setColor(Color.parseColor("#FCFFFFFF"))
                setStroke(dpToPx(3), Color.parseColor("#FF5C8A"))
            }
            elevation = dpToPx(16).toFloat()
        }

        val heartHeader = TextView(this).apply {
            text = "❤️ Моему сокровищу ❤️"
            setTextColor(Color.parseColor("#D81B60"))
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 20f)
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, dpToPx(12))
        }

        val scroll = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dpToPx(320)
            )
        }

        val bodyTv = TextView(this).apply {
            text = loveText
            setTextColor(Color.parseColor("#3A1A26"))
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
            setLineSpacing(dpToPx(4).toFloat(), 1f)
            gravity = Gravity.CENTER
        }
        scroll.addView(bodyTv)

        val closeBtn = TextView(this).apply {
            text = "Закрыть ❤️"
            setTextColor(Color.WHITE)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(dpToPx(22), dpToPx(10), dpToPx(22), dpToPx(10))
            background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = 999f
                setColor(Color.parseColor("#D81B60"))
            }
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = dpToPx(14)
            }
            setOnClickListener { stopSelf() }
        }

        card.addView(heartHeader)
        card.addView(scroll)
        card.addView(closeBtn)
        root.addView(card)

        params.width = dpToPx(320)
        params.height = WindowManager.LayoutParams.WRAP_CONTENT
        try {
            windowManager.updateViewLayout(root, params)
        } catch (_: Exception) {}

        root.scaleX = 0.25f
        root.scaleY = 0.25f
        root.alpha = 0f
        root.animate()
            .scaleX(1f)
            .scaleY(1f)
            .alpha(1f)
            .setDuration(550L)
            .setInterpolator(OvershootInterpolator(1.35f))
            .start()
    }

    private fun createNotification(): Notification {
        val nm = getSystemService(NotificationManager::class.java)
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Подарок",
            NotificationManager.IMPORTANCE_MIN
        ).apply {
            setShowBadge(false)
        }
        nm.createNotificationChannel(channel)

        val openAppIntent = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE
        )

        return Notification.Builder(this, CHANNEL_ID)
            .setContentTitle("Виджет погоды и времени")
            .setContentText("Сюрприз ждёт тебя ❤️")
            .setSmallIcon(android.R.drawable.ic_menu_compass)
            .setContentIntent(openAppIntent)
            .setOngoing(true)
            .build()
    }
}
