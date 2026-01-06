package com.example.paddycrop.screens

data class SavedScanUiModel(
    val id: String,
    val diseaseName: String,
    val diseaseType: String,
    val dateText: String,
    val riskLabel: String?,
    val thumbnailResId: Int
)