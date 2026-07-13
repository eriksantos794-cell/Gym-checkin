package com.gymcheckin.app.util

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

object CameraFileUtils {

    /** Cria um arquivo temporário em cache/camera_photos e retorna sua Uri via FileProvider. */
    fun createCameraOutputUri(context: Context, fileNameHint: String): Uri {
        val dir = File(context.cacheDir, "camera_photos").apply { mkdirs() }
        val file = File(dir, "${fileNameHint}_${System.currentTimeMillis()}.jpg")
        return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    }
}
