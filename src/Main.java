import model.Artist;
import model.Song;
import model.User;
import service.MusicService;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MusicService musicService = new MusicService();

        while (true) {
            System.out.println("\n--------SPOTIFY--------");
            System.out.println("1. Create User");
            System.out.println("2. View Current User");
            System.out.println("3. View Data");
            System.out.println("4. View All Artists");
            System.out.println("5. View All Songs");
            System.out.println("6. Search Songs by Artist");
            System.out.println("7. Filter Songs by Genre");
            System.out.println("8. View Trending Songs");
            System.out.println("9. Exit");
            System.out.println("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter User Id: ");
                    int  userId = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter User Name: ");
                    String userName = sc.nextLine();

                    musicService.createUser(userId, userName);
                    break;

                case 2:
                    User user = musicService.getCurrentUser();
                    if(user == null){
                        System.out.println("User not found");
                    }
                    else {
                        System.out.println(user);
                    }
                    break;

                case 3:
                    musicService.Data();
                    break;

                case 4:
                    List<Artist> artists = musicService.getArtists();
                    if(artists == null){
                        System.out.println("Artist not found");
                    }
                    else {
                        for (Artist artist : artists) {
                            System.out.println(artist);
                        }
                    }
                    break;

                case 5:
                    List<Song> songs = musicService.getSongs();
                    if(songs == null){
                        System.out.println("Song not found");
                    }
                    else {
                        for (Song song : songs) {
                            System.out.println(song);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Enter Artist Name: ");
                    String artistName = sc.nextLine();

                    List<Song> artistSongs = musicService.searchSongsByArtist(artistName);
                    if(artistSongs == null){
                        System.out.println("Artist not found");
                    }
                    else {
                        for (Song song : artistSongs) {
                            System.out.println(song);
                        }
                    }
                    break;

                case 7:
                    System.out.println("Enter Genre: ");
                    String genre = sc.nextLine();

                    List<Song> genreSongs = musicService.filterSongsByGenre(genre);
                    if(genreSongs == null){
                        System.out.println("Genre not found");
                    }
                    else {
                        for (Song song : genreSongs) {
                            System.out.println(song);
                        }
                    }
                    break;

                case 8:
                    List<Song> trendingSongs = musicService.getTrendingSongs();
                    if (trendingSongs == null || trendingSongs.isEmpty()) {
                        System.out.println("No songs found");
                    }
                    else {
                        System.out.println("Trending Songs:");
                        for (Song song : trendingSongs) {
                            System.out.println(song);
                        }
                    }
                    break;

                case 9:
                    System.out.println("Exit");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }

        }

    }
}
