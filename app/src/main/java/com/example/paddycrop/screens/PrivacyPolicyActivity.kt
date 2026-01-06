package com.example.paddycrop.screens

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R

class PrivacyPolicyActivity : AppCompatActivity() {

    private lateinit var btnBack: ImageButton
    private lateinit var tvContactEmail: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_privacy_policy)

        bindViews()
        setupClicks()
    }

    private fun bindViews() {
        btnBack = findViewById(R.id.ib_back_arrow)
        tvContactEmail = findViewById(R.id.tv_contact_email)
    }

    private fun setupClicks() {
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Optional: open mail client on clicking the email text (even if autoLink works)
        tvContactEmail.setOnClickListener {
            val email = tvContactEmail.text?.toString()?.trim().orEmpty()
            if (email.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:$email")
                }
                // Let Android choose the best email app
                startActivity(Intent.createChooser(intent, getString(R.string.section6_title)))
            }
        }
    }
}
