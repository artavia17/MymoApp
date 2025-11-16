package com.app.mymo.domain.usecases

import androidx.compose.ui.graphics.ImageBitmap

expect class CameraCapture() {
    suspend fun capturePhoto(): ImageBitmap?
}
