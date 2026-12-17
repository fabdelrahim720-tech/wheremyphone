package com.example.findphone

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this).apply {
            text = "أين أنت يا هاتفي - التطبيق يعمل"
            textSize = 22f
            setPadding(40, 120, 40, 40)
        }

        setContentView(textView)
    }
}
