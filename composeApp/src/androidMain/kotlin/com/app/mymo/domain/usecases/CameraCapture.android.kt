package com.app.mymo.domain.usecases

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.FileProvider
import android.graphics.BitmapFactory
import java.io.File
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

actual class CameraCapture {
    private var context: Context? = null
    private var photoUri: Uri? = null

    fun setContext(context: Context) {
        this.context = context
    }

    fun createImageUri(context: Context): Uri {
        val photoFile = File(context.cacheDir, "photo_${System.currentTimeMillis()}.jpg")
        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            photoFile
        )
    }

    actual suspend fun capturePhoto(): ImageBitmap? {
        return null // Implementación simplificada por ahora
    }
}

@Composable
fun rememberCameraCapture(onPhotoCaptured: (ImageBitmap?) -> Unit): () -> Unit {
    val context = LocalContext.current
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && imageUri != null) {
            try {
                val inputStream = context.contentResolver.openInputStream(imageUri!!)
                val bitmap = BitmapFactory.decodeStream(inputStream)
                inputStream?.close()
                onPhotoCaptured(bitmap.asImageBitmap())
            } catch (e: Exception) {
                onPhotoCaptured(null)
            }
        } else {
            onPhotoCaptured(null)
        }
    }

    return {
        val photoFile = File(context.cacheDir, "photo_${System.currentTimeMillis()}.jpg")
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            photoFile
        )
        imageUri = uri
        launcher.launch(uri)
    }
}
