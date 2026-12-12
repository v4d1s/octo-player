package app.winters.octo.catalog

import app.winters.octo.subsonic.ArtistRef
import app.winters.octo.subsonic.Song

// Keep the order of the song's credits, with the primary artist for older servers.
fun Song.linkedArtists(): List<ArtistRef> = artists
    .filter { it.id.isNotBlank() && it.name.isNotBlank() }
    .distinctBy { it.id }
    .ifEmpty { listOfNotNull(artistId?.takeIf(String::isNotBlank)?.let { ArtistRef(it, artist.orEmpty()) }) }
