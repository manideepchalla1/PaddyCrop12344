package com.example.paddycrop.screens

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.paddycrop.databinding.ActivitySavedScansBinding
import com.example.paddycrop.R


class SavedScansActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySavedScansBinding
    private val adapter = SavedScansAdapter { /* TODO: Open details */ }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySavedScansBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbarSavedScans.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.rvSavedScans.layoutManager = LinearLayoutManager(this)
        binding.rvSavedScans.adapter = adapter

        adapter.submitList(getSampleData())
    }

    private fun getSampleData(): List<SavedScanUiModel> {
        return listOf(
            SavedScanUiModel("1", "Rice Blast", "Fungal", "15 Oct 2024", "High Risk", R.drawable.img_preview_placeholder),
            SavedScanUiModel("2", "Brown Spot", "Fungal", "12 Oct 2024", "Medium Risk", R.drawable.img_preview_placeholder),
            SavedScanUiModel("3", "Healthy", "Healthy", "10 Oct 2024", null, R.drawable.img_preview_placeholder),
            SavedScanUiModel("4", "Sheath Blight", "Fungal", "8 Oct 2024", "High Risk", R.drawable.img_preview_placeholder)
        )
    }
}
