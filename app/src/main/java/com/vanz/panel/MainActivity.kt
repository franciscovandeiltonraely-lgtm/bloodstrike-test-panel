
package com.vanz.panel

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private var aimEnabled = false
    private var headshotEnabled = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(15, 15, 25))
        }

        val title = TextView(this).apply {
            text = "VANZ PANEL"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val aim = Button(this).apply {
            text = "AIM ASSIST: OFF"
            setOnClickListener {
                aimEnabled = !aimEnabled
                text = if (aimEnabled)
                    "AIM ASSIST: ON"
                else "AIM ASSIST: OFF"
            }
        }

        val headshot = Button(this).apply {
            text = "HEADSHOT MODE: OFF"
            setOnClickListener {
                headshotEnabled = !headshotEnabled
                text = if (headshotEnabled)
                    "HEADSHOT MODE: ON"
                else "HEADSHOT MODE: OFF"
            }
        }

        val status = TextView(this).apply {
            text = "PRIVATE TEST PANEL"
            textSize = 14f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(aim)
        layout.addView(headshot)

        setContentView(layout)
    }
}
