package com.example.deeplinkdemo

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class TransferActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val deepLink: Uri? = intent?.data
        val to = deepLink?.getQueryParameter("to")
        val amount = deepLink?.getQueryParameter("amount")

        // 漏洞点：直接转发外部传入的参数，不做任何校验。
        val forwardIntent = Intent(this, ConfirmTransferActivity::class.java).apply {
            putExtra("to", to)
            putExtra("amount", amount)
        }
        startActivity(forwardIntent)
        finish()
    }
}
