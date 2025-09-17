package com.ehika.kaknowandanswer.functions

import android.content.Context
import android.content.res.AssetFileDescriptor
import android.media.MediaPlayer
import android.net.Uri

object Other {

    fun getSizeofTheFile(context: Context, Uri: Uri): Long {
        val fileDescriptor: AssetFileDescriptor? =
            context.contentResolver.openAssetFileDescriptor(Uri, "r")
        return fileDescriptor!!.length
    }

    fun getLengthOfTheVideo(context: Context, Uri: Uri):Int {
        val mp: MediaPlayer = MediaPlayer.create(context, android.net.Uri.parse(Uri.toString()))
        var duration: Int = mp.duration
        mp.release()
        duration /= 1000
        return duration
    }
}