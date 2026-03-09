package com.example.deeplinkdemo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmTransferActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val to = intent.getStringExtra("to") ?: "Unknown"
        val amount = intent.getStringExtra("amount") ?: "0"

        val textView = TextView(this).apply {
            textSize = 20f
            text = "即将转账给: $to\n金额: $amount"
            setPadding(48, 48, 48, 48)
        }

        setContentView(textView)
    }
}
