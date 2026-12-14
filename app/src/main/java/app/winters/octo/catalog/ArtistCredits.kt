package app.winters.octo.catalog

import app.winters.octo.subsonic.ArtistRef
import app.winters.octo.subsonic.Song
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

internal fun Song.artistCredits(): String = linkedArtists().let { if (it.isEmpty()) "" else Json.encodeToString(it) }

internal fun String.readCredits(): List<ArtistRef> = if (isEmpty()) emptyList() else Json.decodeFromString(this)

// Take one copy's credits intact. Never combine native ids from different servers.
internal fun List<SourceTrackEntity>.creditsFor(source: String): List<ArtistRef> =
    filter { it.sourceId == source }.sortedBy { it.nativeId }
        .map { it.artistCredits.readCredits() }
        .maxWithOrNull(compareBy<List<ArtistRef>> { it.size }.thenBy { refs -> refs.count { it.id.isNotBlank() } })
        .orEmpty()
