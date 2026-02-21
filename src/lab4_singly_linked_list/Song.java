public class Song {
    String title;
    String artist;

    // Constructor and getters...
    public Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String setTitle(String title) {
        this.title = title;
        return title;
    }

    public String setArtist(String artist) {
        this.artist = artist;
        return artist;
    }
}