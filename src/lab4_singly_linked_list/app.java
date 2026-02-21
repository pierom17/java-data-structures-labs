package lab4_singly_linked_list;

import java.util.Scanner;

import org.w3c.dom.Node;

public class app {
    private static void printMenu() {
        System.out.print("Playlist Manager: Main Menu");
        System.out.println("Type '1': Add song");
        System.out.println("Type '2': Remove song");
        System.out.println("Type '3' Display playlist");
        System.out.println("Type '4': Play next song");
        System.out.println("Type '6': Exit");
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        Scanner scanner = new Scanner(System.in);

        boolean listening = true;
        while (listening) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": {
                    System.out.print("Song title: ");
                    String title = scanner.nextLine();

                    System.out.print("Artist Name: ");
                    String artist = scanner.nextLine();

                    try {
                        playlist.addSong(new Song(title, artist));
                        System.out.println("Added: \"" + title.trim() + "\" by " + artist.trim());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }
                case "2": {
                    System.out.print("Enter title to remove: ");
                    String title = scanner.nextLine();

                    boolean removed = playlist.removeSong(title);
                    if (removed) {
                        System.out.println("Removed song enter title: " + title.trim());
                    } else {
                        System.out.println("No song found with title: " + title.trim());
                    }
                    break;
                }
                case "3": {
                    playlist.displayPlaylist();
                    break;
                }
                case "4":
                    // String playing = playlist.playNext();
                    playlist.playNext();
                    Song playing = playlist.getCurrentSong();
                    if (playing == null) {
                        System.out.println("Nothing to play. Playlist is empty.");
                    } else {
                        System.out.println("Now playing: " + playing);
                    }
                    break;

                case "6": {
                    listening = false;
                    System.out.println("Goodbye!");
                    break;
                }
                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}
