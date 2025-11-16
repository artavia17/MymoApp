package com.app.mymo.domain.usecases

import androidx.compose.ui.graphics.ImageBitmap

data class QRScanResult(
    val content: String,
    val format: String,
    val timestamp: Long = System.currentTimeMillis()
)

expect class QRScanner() {
    suspend fun scanImage(image: ImageBitmap): QRScanResult?
}
