package service;

import model.Artist;
import model.Song;
import model.User;
import repository.ArtistRepository;
import repository.SongRepository;
import repository.UserRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MusicService {
    private SongRepository songRepository;
    private UserRepository userRepository;
    private ArtistRepository artistRepository;

    public MusicService() {
        this.songRepository = new SongRepository();
        this.userRepository = new UserRepository();
        this.artistRepository = new ArtistRepository();
    }

    public void createUser(int userId, String userName) {
        User user = new User(userId, userName);
        userRepository.saveUser(user);
        System.out.println("User created");
    }

    public User getCurrentUser() {
        return userRepository.getCurrentUser();
    }

    public boolean hasUser() {
        return userRepository.hasUser();
    }

    public void addArtist(Artist artist) {
        artistRepository.addArtist(artist);
    }

    public void removeArtist(Artist artist) {
        artistRepository.removeArtist(artist);
    }

    public void addSong(Song song) {
        songRepository.addSong(song);
    }

    public void removeSong(Song song) {
        songRepository.removeSong(song);
    }

    public List<Artist> getArtists() {
        return artistRepository.getArtists();
    }

    public List<Song> getSongs() {
        return songRepository.getSongs();
    }

    public List<Song> filterSongsByGenre(String genre) {
        return songRepository.filterByGenre(genre);
    }

    public List<Song> getTrendingSongs() {
        List<Song> allSongs = new ArrayList<>(songRepository.getSongs());

        Collections.sort(allSongs, new Comparator<Song>() {
            @Override
            public int compare(Song song1, Song song2) {
                if (song1.getViews() < song2.getViews()) {
                    return 1;
                } else if (song1.getViews() > song2.getViews()) {
                    return -1;
                } else {
                    return 0;
                }
            }
        });

        return allSongs;
    }



    public void Data() {
        Artist artist1 = new Artist(101, "Karthik", "Melody", 100000000);
        Artist artist2 = new Artist(102, "Vijay Antony", "AllType", 1500000);
        Artist artist3 = new Artist(103, "Adhi", "pop", 1548600);

        artistRepository.addArtist(artist1);
        artistRepository.addArtist(artist2);
        artistRepository.addArtist(artist3);

        Song song1 = new Song(1, "Venmathi", artist1, "oldMovie", "Melody", 4, 15000000);
        Song song2 = new Song(2, "adada pazhai", artist2, "paiya", "Romantic", 4, 20000000);
        Song song3 = new Song(3, "Arabic Kuthu", artist3, "Jailer", "Mass", 3, 1600000);
        Song song4 = new Song(4, "Vinnaithaandi Varuvaayaa", artist2, "VTV", "Romantic", 4, 1200000);
        Song song5 = new Song(5, "Adiye", artist3, "Bachelor", "Romantic", 4, 900000);

        songRepository.addSong(song1);
        songRepository.addSong(song2);
        songRepository.addSong(song3);
        songRepository.addSong(song4);
        songRepository.addSong(song5);

        System.out.println("Songs created");
    }

    public List<Song> searchSongsByArtist(String artistName) {
        return songRepository.searchByArtist(artistName);
    }
}
