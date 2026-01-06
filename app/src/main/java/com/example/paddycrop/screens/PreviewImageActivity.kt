package com.example.paddycrop.screens

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class PreviewImageActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_IMAGE_URI = "image_uri"

        // Use RESULT_FIRST_USER or above for custom result codes
        const val RESULT_RETAKE = RESULT_FIRST_USER + 1
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preview_image)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarPreview)
        toolbar.setNavigationOnClickListener { finish() }

        val ivPreview = findViewById<ImageView>(R.id.ivPreview)
        val btnClose = findViewById<ImageButton>(R.id.btnClose)
        val btnRetake = findViewById<MaterialButton>(R.id.btnRetake)
        val btnIdentify = findViewById<MaterialButton>(R.id.btnIdentify)

        val uriString = intent.getStringExtra(EXTRA_IMAGE_URI)
        val imageUri: Uri? = uriString?.let { runCatching { Uri.parse(it) }.getOrNull() }

        if (imageUri != null) {
            ivPreview.setImageURI(imageUri)
        } else {
            ivPreview.setImageResource(R.drawable.img_preview_placeholder)
        }

        btnClose.setOnClickListener { finish() }

        // RETAKE -> return to CaptureLeafFragment (caller)
        btnRetake.setOnClickListener {
            setResult(RESULT_RETAKE)
            finish()
        }

        // IDENTIFY -> open DiseaseDetailsActivity
        btnIdentify.setOnClickListener {
            // Example data (replace with your real detection result)
            val detailsIntent = DiseaseDetailsActivity.Args.createIntent(
                context = this,
                title = getString(R.string.sample_rice_blast),
                type = getString(R.string.sample_fungal_disease),
                risk = getString(R.string.risk_high),
                imageRes = R.drawable.img_preview_placeholder
            )

            startActivity(detailsIntent)
            // optional: finish preview so back goes to camera/home directly
            // finish()
        }
    }
}
