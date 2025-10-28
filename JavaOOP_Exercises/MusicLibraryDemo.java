import java.util.ArrayList;
import java.util.Random;

class Song {
    private String title;
    private String artist;

    // Constructor
    public Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    // toString method for display
    public String toString() {
        return "\"" + title + "\" by " + artist;
    }
}

class MusicLibrary {
    private ArrayList<Song> songs = new ArrayList<>();
    private Random rand = new Random();

    // Add a song
    public void addSong(Song song) {
        songs.add(song);
        System.out.println("Added: " + song);
    }

    // Remove a song
    public void removeSong(Song song) {
        if (songs.remove(song)) {
            System.out.println("Removed: " + song);
        } else {
            System.out.println("Song not found: " + song);
        }
    }

    // Play a random song
    public void playRandomSong() {
        if (songs.isEmpty()) {
            System.out.println("No songs in the library!");
            return;
        }
        int idx = rand.nextInt(songs.size());
        Song randomSong = songs.get(idx);
        System.out.println("Now playing: " + randomSong);
    }

    // Print all songs
    public void printLibrary() {
        System.out.println("Music Library:");
        for (Song s : songs) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();

        Song s1 = new Song("Shape of You", "Ed Sheeran");
        Song s2 = new Song("Bohemian Rhapsody", "Queen");
        Song s3 = new Song("Blinding Lights", "The Weeknd");

        library.addSong(s1);
        library.addSong(s2);
        library.addSong(s3);

        library.printLibrary();

        library.playRandomSong();

        library.removeSong(s2);
        library.printLibrary();

        library.playRandomSong();
    }
}