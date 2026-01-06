package com.example.paddycrop.screens

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R

class Onboarding2Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // MUST match layout file name
        setContentView(R.layout.activity_onboarding2)

        // MUST exist in XML
        val btnNext = findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {
            startActivity(
                Intent(this@Onboarding2Activity, Onboarding3Activity::class.java)
            )
        }
    }
}
