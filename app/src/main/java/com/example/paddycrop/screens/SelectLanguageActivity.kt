package  com.example.paddycrop.screens// CHANGE TO YOUR PACKAGE NAME

import android.content.res.ColorStateList
import android.os.Bundle
import android.util.TypedValue
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.core.content.ContextCompat
import com.google.android.material.card.MaterialCardView
import com.example.paddycrop.R  // CHANGE TO YOUR R IMPORT

class SelectLanguageActivity : AppCompatActivity() {

    private var selectedLanguageTag: String = "en"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_select_language)

        // Get current app locale if set before
        val current = AppCompatDelegate.getApplicationLocales().toLanguageTags()
        if (current.isNotBlank()) selectedLanguageTag = current

        updateSelectionUI()

        findViewById<MaterialCardView>(R.id.cardLanguageEnglish).setOnClickListener {
            selectedLanguageTag = "en"
            updateSelectionUI()
        }

        findViewById<MaterialCardView>(R.id.cardLanguageTelugu).setOnClickListener {
            selectedLanguageTag = "te"
            updateSelectionUI()
        }

        findViewById<MaterialCardView>(R.id.cardLanguageHindi).setOnClickListener {
            selectedLanguageTag = "hi"
            updateSelectionUI()
        }

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnContinue).setOnClickListener {
            applyAppLanguage(selectedLanguageTag)
        }
    }

    private fun applyAppLanguage(languageTag: String) {
        val locales = LocaleListCompat.forLanguageTags(languageTag)
        AppCompatDelegate.setApplicationLocales(locales)
        // Activity recreates automatically
    }

    private fun updateSelectionUI() {
        updateCardSelection(R.id.cardLanguageEnglish, selectedLanguageTag == "en")
        updateCardSelection(R.id.cardLanguageTelugu, selectedLanguageTag == "te")
        updateCardSelection(R.id.cardLanguageHindi, selectedLanguageTag == "hi")
    }

    private fun updateCardSelection(cardId: Int, isSelected: Boolean) {
        val card = findViewById<MaterialCardView>(cardId)
        if (isSelected) {
            card.strokeWidth = dpToPx(3f)
            card.setStrokeColor(ContextCompat.getColor(this, R.color.brand_green))
        } else {
            card.strokeWidth = 0
        }
    }


    private fun dpToPx(dp: Float): Int {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP, dp, resources.displayMetrics
        ).toInt()
    }
}
