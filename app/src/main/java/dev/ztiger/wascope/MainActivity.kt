package dev.ztiger.wascope

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 48, 28, 28)
            setBackgroundColor(0xFF101714.toInt())
        }

        val title = TextView(this).apply {
            text = "WAScope Mobile"
            textSize = 28f
            setTextColor(0xFFE8F5EC.toInt())
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Your WhatsApp chat list, your choice."
            textSize = 15f
            setTextColor(0xFFB8C9BE.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }

        val status = TextView(this).apply {
            text = "Stage 1 · Android foundation installed"
            textSize = 14f
            setTextColor(0xFF9FE3B5.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 24)
        }

        val permissionButton = Button(this).apply {
            text = "Open Accessibility Settings"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        val note = TextView(this).apply {
            text = "Accessibility access is optional until you enable it. The current prototype only detects when WhatsApp is opened. It does not read messages or hide chats yet."
            textSize = 13f
            setTextColor(0xFFB8C9BE.toInt())
            setPadding(0, 24, 0, 0)
        }

        root.addView(title, matchWrap())
        root.addView(subtitle, matchWrap())
        root.addView(status, matchWrap())
        root.addView(permissionButton, matchWrap())
        root.addView(note, matchWrap())
        setContentView(root)
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}
