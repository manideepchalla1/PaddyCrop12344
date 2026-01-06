package com.example.paddycrop.screens

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R

class Onboarding3Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ⚠️ MUST MATCH FILE NAME
        setContentView(R.layout.activity_onboarding3)

        val btnStartNow = findViewById<Button>(R.id.btnStartNow)

        // DEBUG LOG (IMPORTANT)
        Log.d("Onboarding3", "Button found: $btnStartNow")

        btnStartNow.setOnClickListener {
            Log.d("Onboarding3", "Start Now clicked")

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
