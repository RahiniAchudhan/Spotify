package repository;

import model.Song;

import java.util.ArrayList;
import java.util.List;

public class SongRepository {
    private  List<Song> songs = new ArrayList<Song>();

    public SongRepository() {
    }

    public SongRepository(List<Song> songs) {
        this.songs = songs;
    }

    public void addSong(Song song){
        songs.add(song);
    }

    public void removeSong(Song song){
        songs.remove(song);
    }

    public void updateSong(Song song){
        songs.add(song);
    }


    public List<Song> getSongs() {
        return songs;
    }

    public List<Song> searchByArtist(String artistName) {
        List<Song> result = new ArrayList<>();
        for (Song song : songs) {
            if (song.getArtist() != null
                    && song.getArtist().getArtistName() != null
                    && song.getArtist().getArtistName().equalsIgnoreCase(artistName)) {
                result.add(song);
            }
        }
        return result;
    }

    public List<Song> filterByGenre(String genreName) {
        List<Song> result = new ArrayList<>();
        for (Song song : songs) {
            if(song.getGenreName().equalsIgnoreCase(genreName)) {
                result.add(song);
            }
        }
        return result;
    }
}

