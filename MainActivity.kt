package com.example.paymentalert

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(48, 96, 48, 48)
        }

        fun addText(t: String) = root.addView(TextView(this).apply {
            text = t; textSize = 16f; setPadding(0, 24, 0, 8)
        })

        fun addButton(t: String, onClick: () -> Unit) = root.addView(Button(this).apply {
            text = t; setOnClickListener { onClick() }
        })

        addText("Payment Alert\nPaisa aate hi awaaz mein bolega.\nNeeche 4 step ek baar kar lo:")

        addButton("1. Notification Access ON karo") {
            startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
        }
        addButton("2. SMS Permission do") {
            requestPermissions(
                arrayOf(Manifest.permission.RECEIVE_SMS, Manifest.permission.READ_SMS), 1
            )
        }
        addButton("3. Battery Optimization band karo") {
            startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS))
        }
        addButton("4. Test Awaaz") {
            Speaker.announce(this, "500")
        }

        setContentView(root)
    }
}
