package com.example.paddycrop.screens

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.databinding.ActivityFertilizerGuideBinding

class FertilizerGuideActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFertilizerGuideBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFertilizerGuideBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbarFertilizerGuide.setNavigationOnClickListener { finish() }

        val openDetails = {
            startActivity(Intent(this, FertilizerDetailsActivity::class.java))
        }

        // Common fertilizers -> details
        binding.cardFertilizerUrea.setOnClickListener { openDetails() }
        binding.cardFertilizerDap.setOnClickListener { openDetails() }
        binding.cardFertilizerMop.setOnClickListener { openDetails() }
        binding.cardFertilizerZinc.setOnClickListener { openDetails() }
    }
}
