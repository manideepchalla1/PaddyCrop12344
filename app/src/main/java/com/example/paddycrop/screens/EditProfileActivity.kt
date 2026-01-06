package com.example.paddycrop.screens

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.databinding.ActivityEditProfileBinding

class EditProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar back
        binding.toolbarEditProfile.setNavigationOnClickListener {
            finish()
        }

        // Change photo
        binding.fabChangePhoto.setOnClickListener {
            // TODO: open gallery/camera
            Toast.makeText(this, "Change photo clicked", Toast.LENGTH_SHORT).show()
        }

        // Save changes
        binding.btnSaveChanges.setOnClickListener {
            val fullName = binding.etFullName.text?.toString()?.trim().orEmpty()
            val village = binding.etVillage.text?.toString()?.trim().orEmpty()
            val district = binding.etDistrict.text?.toString()?.trim().orEmpty()

            if (fullName.isBlank()) {
                binding.etFullName.error = "Enter full name"
                return@setOnClickListener
            }
            if (village.isBlank()) {
                binding.etVillage.error = "Enter village"
                return@setOnClickListener
            }
            if (district.isBlank()) {
                binding.etDistrict.error = "Enter district"
                return@setOnClickListener
            }

            // TODO: Save to SharedPreferences / Room / Firestore etc.
            Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
