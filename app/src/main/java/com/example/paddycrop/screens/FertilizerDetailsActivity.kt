package com.example.paddycrop.screens

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R
import com.google.android.material.appbar.MaterialToolbar

class FertilizerDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fertilizer_details)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_fertilizer_details)
        setSupportActionBar(toolbar)

        toolbar.setNavigationOnClickListener { finish() }
    }
}
