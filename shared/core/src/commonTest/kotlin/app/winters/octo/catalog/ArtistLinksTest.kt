package app.winters.octo.catalog

import app.winters.octo.subsonic.ArtistRef
import app.winters.octo.subsonic.Song
import org.junit.Assert.assertEquals
import org.junit.Test

class ArtistLinksTest {
    @Test
    fun keepsCreditedArtistsInOrderOncePerId() {
        val first = ArtistRef("first", "A Band, Inc.")
        val second = ArtistRef("second", "Guest")
        val song = Song("song", artists = listOf(first, ArtistRef("", "Unknown"), second, first.copy(name = "Alias")))
        assertEquals(listOf(first, second), song.linkedArtists())
    }

    @Test
    fun thePrimaryArtistIsTheFallbackForMissingCredits() {
        val song = Song("song", artist = "A & B", artistId = "band", artists = listOf(ArtistRef("", "Guest")))
        assertEquals(listOf(ArtistRef("band", "A & B")), song.linkedArtists())
        assertEquals(emptyList<ArtistRef>(), song.copy(artistId = null).linkedArtists())
    }
}
