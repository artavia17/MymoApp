package com.app.mymo.domain.usecases

import androidx.compose.ui.graphics.ImageBitmap

actual class CameraCapture {
    actual suspend fun capturePhoto(): ImageBitmap? {
        // TODO: Implementar captura de cámara para iOS
        return null
    }
}
