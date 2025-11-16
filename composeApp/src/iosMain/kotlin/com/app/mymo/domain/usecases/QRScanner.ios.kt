package com.app.mymo.domain.usecases

import androidx.compose.ui.graphics.ImageBitmap

actual class QRScanner {
    actual suspend fun scanImage(image: ImageBitmap): QRScanResult? {
        // TODO: Implementar escaneo QR para iOS
        return null
    }
}
