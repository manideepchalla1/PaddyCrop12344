package com.example.paddycrop.screens

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.paddycrop.R

class ForgotPasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnSend = findViewById<Button>(R.id.btnSend)

        // Back arrow
        toolbar.setNavigationOnClickListener {
            finish()
        }

        btnSend.setOnClickListener {

            val email = etEmail.text.toString().trim()

            if (email.isEmpty()) {
                etEmail.error = "Email required"
                return@setOnClickListener
            }

            // 🔍 DEBUG (you WILL see this)
            Toast.makeText(this, "Send Reset clicked", Toast.LENGTH_SHORT).show()

            // ✅ NAVIGATION
            val intent = Intent(
                this@ForgotPasswordActivity,
                ResetLinkSentActivity::class.java
            )
            intent.putExtra("email", email)
            startActivity(intent)
        }
    }
}
