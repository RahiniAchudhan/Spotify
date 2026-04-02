package model;

public class Artist {
    private int artistId;
    private String artistName;
    private String artistGenre;
    private int followers;

    public Artist() {
    }
    public Artist(int artistId, String artistName, String artistGenre, int followers){
        this.artistId = artistId;
        this.artistName = artistName;
        this.artistGenre = artistGenre;
        this.followers = followers;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public int getArtistId() {
        return artistId;
    }

    public void setArtistId(int artistId) {
        this.artistId = artistId;
    }

    public String getArtistGenre() {
        return artistGenre;
    }

    public void setArtistGenre(String artistGenre) {
        this.artistGenre = artistGenre;
    }

    public int getFollowers() {
        return followers;
    }

    public void setFollowers(int followers) {
        this.followers = followers;
    }

    @Override
    public String toString() {
        return "Artist{" +
                "artistId='" + artistId + '\'' +
                ", artistName='" + artistName + '\'' +
                ", artistGenre='" + artistGenre + '\'' +
                ", followers=" + followers +
                '}';
    }

}
