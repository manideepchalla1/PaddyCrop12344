package com.example.paddycrop.screens

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Forgot Password
        findViewById<TextView>(R.id.tvForgot).setOnClickListener {
            Toast.makeText(this, "Forgot clicked", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }

        // Signup
        findViewById<TextView>(R.id.tvSignup).setOnClickListener {
            Toast.makeText(this, "Signup clicked", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, SignupActivity::class.java))
        }

        // LOGIN button click (change id to your actual login button id)
        findViewById<TextView>(R.id.btnLogin).setOnClickListener {
            // TODO: validate credentials here
            val isValid = true

            if (isValid) {
                openHome()
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun openHome() {
        // MainActivity should host the BottomNav + HomeFragment
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
    }
}
