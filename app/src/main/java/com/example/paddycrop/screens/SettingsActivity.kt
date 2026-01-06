package com.example.paddycrop.screens

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.paddycrop.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private val prefs by lazy { getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar back
        binding.toolbarSettings.setNavigationOnClickListener { finish() }

        // Init switch state
        val isDark = prefs.getBoolean(KEY_DARK_MODE, false)
        binding.switchDarkMode.isChecked = isDark

        // Toggle dark mode
        binding.switchDarkMode.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean(KEY_DARK_MODE, checked).apply()
            AppCompatDelegate.setDefaultNightMode(
                if (checked) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        // App language
        binding.cardAppLanguage.setOnClickListener {
            startActivity(Intent(this, SelectLanguageActivity::class.java))
        }

        // Privacy Policy
        binding.cardPrivacyPolicy.setOnClickListener {
            startActivity(Intent(this, PrivacyPolicyActivity::class.java))
        }

        // Terms of Service
        binding.cardTerms.setOnClickListener {
            startActivity(Intent(this, TermsOfServiceActivity::class.java))
        }
    }

    companion object {
        private const val PREFS_NAME = "paddy_prefs"
        private const val KEY_DARK_MODE = "pref_dark_mode"
    }
}
