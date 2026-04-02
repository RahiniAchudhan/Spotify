package model;

public class Song {
    private int songId;
    private String songName;
    private Artist artist;
    private String albumName;
    private String genreName;
    private int duration;
    private int views;
    public Song() {
    }
    public Song(int songId, String songName, Artist artist , String albumName, String genreName, int duration, int views) {
        this.songId = songId;
        this.songName = songName;
        this.artist = artist;
        this.albumName = albumName;
        this.genreName = genreName;
        this.duration = duration;
        this.views = views;
    }

    public int getSongId() {
        return songId;
    }

    public void setSongId(int songId) {
        this.songId = songId;
    }

    public String getSongName() {
        return songName;
    }

    public void setSongName(String songName) {
        this.songName = songName;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public String getAlbumName() {
        return albumName;
    }

    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }

    public String getGenreName() {
        return genreName;
    }

    public void setGenreName(String genreName) {
        this.genreName = genreName;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    @Override
    public String toString() {
        return "Song ID: " + songId +
                " | Name: " + songName +
                " | Artist: " + (artist != null ? artist.getArtistName() : "N/A") +
                " | Album: " + albumName +
                " | Genre: " + genreName +
                " | Duration: " + duration +
                " | Views: " + views;
    }

}
