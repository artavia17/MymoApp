package com.app.mymo.domain.usecases

import android.graphics.Bitmap
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage
import kotlinx.coroutines.tasks.await

actual class QRScanner {
    private val scanner = BarcodeScanning.getClient()

    actual suspend fun scanImage(image: ImageBitmap): QRScanResult? {
        return try {
            val androidBitmap: Bitmap = image.asAndroidBitmap()
            val inputImage = InputImage.fromBitmap(androidBitmap, 0)

            val barcodes = scanner.process(inputImage).await()

            barcodes.firstOrNull()?.let { barcode ->
                QRScanResult(
                    content = barcode.rawValue ?: "",
                    format = getBarcodeFormat(barcode.format)
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun getBarcodeFormat(format: Int): String {
        return when (format) {
            Barcode.FORMAT_QR_CODE -> "QR_CODE"
            Barcode.FORMAT_CODE_128 -> "CODE_128"
            Barcode.FORMAT_CODE_39 -> "CODE_39"
            Barcode.FORMAT_CODE_93 -> "CODE_93"
            Barcode.FORMAT_EAN_8 -> "EAN_8"
            Barcode.FORMAT_EAN_13 -> "EAN_13"
            Barcode.FORMAT_UPC_A -> "UPC_A"
            Barcode.FORMAT_UPC_E -> "UPC_E"
            Barcode.FORMAT_PDF417 -> "PDF417"
            Barcode.FORMAT_AZTEC -> "AZTEC"
            Barcode.FORMAT_DATA_MATRIX -> "DATA_MATRIX"
            else -> "UNKNOWN"
        }
    }
}
