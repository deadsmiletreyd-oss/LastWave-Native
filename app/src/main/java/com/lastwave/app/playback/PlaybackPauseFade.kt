package com.lastwave.app.playback

import android.os.SystemClock
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/** Audio fades must keep advancing when an OEM suspends background UI animation frames. */
internal class PlaybackPauseFade(
    private val scope: CoroutineScope,
    private val onGain: (Float) -> Unit,
    private val onEnd: (completed: Boolean) -> Unit,
    private val nowMs: () -> Long = SystemClock::elapsedRealtime,
) {
    private var job: Job? = null
    private var started = false
    private var ended = false
    private var endGain: Float = 0f

    fun start(durationMs: Long = 300L, fromGain: Float = 1f, toGain: Float = 0f) {
        if (started || ended) return
        started = true
        val duration = durationMs.coerceAtLeast(1L)
        val startGain = fromGain.coerceIn(0f, 1f)
        endGain = toGain.coerceIn(0f, 1f)
        job = scope.launch(start = CoroutineStart.LAZY) {
            val startedAtMs = nowMs()
            while (isActive) {
                val elapsedMs = (nowMs() - startedAtMs).coerceAtLeast(0L)
                val t = (elapsedMs.toFloat() / duration.toFloat()).coerceIn(0f, 1f)
                val gain = startGain + (endGain - startGain) * t
                onGain(gain)
                if (elapsedMs >= duration) {
                    finish(completed = true)
                    return@launch
                }
                delay(minOf(16L, (duration - elapsedMs).coerceAtLeast(0L)))
            }
        }
        job?.start()
    }

    fun end() = finish(completed = true)

    fun cancel() = finish(completed = false)

    private fun finish(completed: Boolean) {
        if (ended) return
        ended = true
        job?.cancel()
        job = null
        if (completed) onGain(endGain)
        onEnd(completed)
    }
}
