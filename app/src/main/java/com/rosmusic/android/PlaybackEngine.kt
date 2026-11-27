package com.rosmusic.android

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

/**
 * Playback foundation. A provider adapter will supply playable media URLs.
 * AutoMix and Crossfade are not implemented yet; this class is the initial player layer.
 */
class PlaybackEngine(context: Context) {
    enum class TransitionMode { AUTOMIX, CROSSFADE, NORMAL }

    private val player = ExoPlayer.Builder(context.applicationContext).build()

    fun play(url: String) {
        player.setMediaItem(MediaItem.fromUri(url))
        player.prepare()
        player.play()
    }

    fun pause() = player.pause()

    fun isPlaying(): Boolean = player.isPlaying

    fun release() = player.release()
}
