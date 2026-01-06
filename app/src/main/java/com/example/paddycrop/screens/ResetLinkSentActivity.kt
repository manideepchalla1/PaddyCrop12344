package com.example.paddycrop.screens

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.paddycrop.R

class ResetLinkSentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reset_link_sent)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)
        val btnBackLogin = findViewById<Button>(R.id.btnBackLogin)
        val tvResend = findViewById<TextView>(R.id.tvResend)

        toolbar.setNavigationOnClickListener {
            finish()
        }

        val email = intent.getStringExtra("email") ?: ""
        tvMessage.text = "We have sent a password reset link to\n$email"

        btnBackLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        tvResend.setOnClickListener {
            finish()
        }
    }
}
