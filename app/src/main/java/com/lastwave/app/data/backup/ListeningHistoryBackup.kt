package com.lastwave.app.data.backup

import com.lastwave.app.data.local.db.ListeningHistoryEntity
import kotlinx.serialization.Serializable

/**
 * Portable listening-history snapshot for backup/export.
 *
 * Adapted from the backup/listening-stats concept in BitChord
 * (https://github.com/kushagrasinghx/BitChord, Kushagra Singh and contributors),
 * reshaped to LastWave's Room history schema.
 */
@Serializable
data class BackupListeningEvent(
    val eventId: String,
    val trackKey: String,
    val title: String,
    val artist: String,
    val album: String = "",
    val listenedAtMillis: Long,
    val durationMs: Long = 0L,
    val source: String = "local",
    val sourceAccount: String = "",
)

fun ListeningHistoryEntity.toBackupListeningEvent(): BackupListeningEvent =
    BackupListeningEvent(
        eventId = eventId,
        trackKey = trackKey,
        title = title,
        artist = artist,
        album = album,
        listenedAtMillis = listenedAtMillis,
        durationMs = durationMs,
        source = source,
        sourceAccount = sourceAccount,
    )

fun BackupListeningEvent.toListeningHistoryEntity(): ListeningHistoryEntity =
    ListeningHistoryEntity(
        eventId = eventId,
        trackKey = trackKey,
        title = title,
        artist = artist,
        album = album,
        listenedAtMillis = listenedAtMillis,
        durationMs = durationMs,
        source = source,
        sourceAccount = sourceAccount,
    )
