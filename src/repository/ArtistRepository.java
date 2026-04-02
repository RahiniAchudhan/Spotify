package repository;

import model.Artist;

import java.util.ArrayList;
import java.util.List;

public class ArtistRepository {
    private List<Artist> artists = new ArrayList<Artist>();

    public ArtistRepository() {
    }

    public ArtistRepository(List<Artist> artists) {
        this.artists = artists;
    }

    public List<Artist> getArtists() {
        return artists;
    }

    public void addArtist(Artist artist) {
        artists.add(artist);
    }

    public void removeArtist(Artist artist) {
        artists.remove(artist);
    }

    public void updateArtist(Artist artist) {
        artists.add(artist);
    }

    public Artist findByName(String artistName) {
        for (Artist artist : artists) {
            if (artist.getArtistName().equalsIgnoreCase(artistName)) {
                return artist;
            }
        }
        return null;
    }

    public boolean existsById(int artistId) {
        for (Artist artist : artists) {
            if (artist.getArtistId() == artistId) {
                return true;
            }
        }
        return false;
    }
}


