package com.example.shale_nammapride.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream

object ImageUtils {

    /**
     * Compresses the image at the given Uri to a smaller size.
     */
    fun compressImage(context: Context, imageUri: Uri): Uri? {
        val inputStream = context.contentResolver.openInputStream(imageUri)
        val bitmap = BitmapFactory.decodeStream(inputStream)
        
        val compressedFile = File(context.cacheDir, "temp_image_${System.currentTimeMillis()}.jpg")
        val outputStream = FileOutputStream(compressedFile)
        
        // Compress to 70% quality
        bitmap.compress(Bitmap.CompressFormat.JPEG, 70, outputStream)
        
        outputStream.flush()
        outputStream.close()
        
        return Uri.fromFile(compressedFile)
    }
}
