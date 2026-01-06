package com.example.paddycrop.screens

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.paddycrop.R

class EmailVerificationActivity : AppCompatActivity() {

    private lateinit var otpFields: List<EditText>
    private lateinit var tvResend: TextView
    private lateinit var btnVerify: Button
    private lateinit var tvEmail: TextView

    private var countdown = 60
    private var canResend = false
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_email_verification)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        tvEmail = findViewById(R.id.tvEmail)
        tvResend = findViewById(R.id.tvResend)
        btnVerify = findViewById(R.id.btnVerify)

        val email = getSharedPreferences("app", MODE_PRIVATE)
            .getString("signupEmail", null)

        if (email == null) {
            finish()
            return
        }

        tvEmail.text = maskEmail(email)

        otpFields = listOf(
            findViewById(R.id.otp1),
            findViewById(R.id.otp2),
            findViewById(R.id.otp3),
            findViewById(R.id.otp4),
            findViewById(R.id.otp5),
            findViewById(R.id.otp6)
        )

        setupOtpInputs()
        startCountdown()

        tvResend.setOnClickListener {
            if (canResend) {
                resetOtp()
                startCountdown()
            }
        }

        btnVerify.setOnClickListener {
            if (otpFields.all { it.text.isNotEmpty() }) {
                // ✅ Navigate to EXISTING screen
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Enter complete OTP", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupOtpInputs() {
        otpFields.forEachIndexed { index, editText ->
            editText.addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && index < otpFields.size - 1) {
                        otpFields[index + 1].requestFocus()
                    }
                }

                override fun beforeTextChanged(
                    s: CharSequence?, start: Int, count: Int, after: Int
                ) {}

                override fun onTextChanged(
                    s: CharSequence?, start: Int, before: Int, count: Int
                ) {}
            })

            editText.setOnKeyListener { _, keyCode, event ->
                if (keyCode == KeyEvent.KEYCODE_DEL &&
                    event.action == KeyEvent.ACTION_DOWN &&
                    editText.text.isEmpty() &&
                    index > 0
                ) {
                    otpFields[index - 1].requestFocus()
                }
                false
            }
        }
    }

    private fun startCountdown() {
        countdown = 60
        canResend = false

        handler.post(object : Runnable {
            override fun run() {
                if (countdown > 0) {
                    tvResend.text = "Resend code in ${countdown}s"
                    countdown--
                    handler.postDelayed(this, 1000)
                } else {
                    tvResend.text = "Resend Code"
                    canResend = true
                }
            }
        })
    }

    private fun resetOtp() {
        otpFields.forEach { it.setText("") }
        otpFields[0].requestFocus()
    }

    private fun maskEmail(email: String): String {
        val parts = email.split("@")
        val name = parts[0]
        return if (name.length <= 2) email
        else name.take(2) + "*".repeat(name.length - 2) + "@" + parts[1]
    }
}
