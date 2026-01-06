package com.example.paddycrop.screens

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R

class Onboarding1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔴 MUST MATCH XML FILE NAME
        setContentView(R.layout.activity_onboarding1)

        // 🔴 MUST MATCH BUTTON ID IN XML
        val btnNext = findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {
            startActivity(Intent(this, Onboarding2Activity::class.java))
        }
    }
}
