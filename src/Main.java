public class Main {
    public static void main(String[] args) {
        // 1. Create artists
        Artist artist1 = new Artist("Daft Punk", "Electronic", 22_000_000);
        Artist artist2 = new Artist("The Weeknd", "R&B / Pop", 105_000_000);
        Artist artist3 = new Artist("Daft Punk", "Electronic", 22_000_000);

        // 2. Create songs
        Song song1 = new Song("Get Lucky", artist1, 248, 950_000_000L);
        Song song2 = new Song("Blinding Lights", artist2, 200, 4_200_000_000L);
        Song song3 = new Song("Starboy", artist2, 230, 3_100_000_000L);
        Song song4 = new Song("Get Lucky", artist3, 248, 1L); // same song, other object

        // Use a setter to update data
        song1.setPlayCount(950_000_005L);

        // 3. Create playlists and add songs
        Playlist chillPlaylist = new Playlist("Evening Vibe", "Student_SE26");
        chillPlaylist.addSong(song1);
        chillPlaylist.addSong(song2);

        Playlist workoutPlaylist = new Playlist("Workout Mix", "Student_SE26");
        workoutPlaylist.addSong(song2);
        workoutPlaylist.addSong(song3);

        Playlist chillCopy = new Playlist("Evening Vibe", "Student_SE26");
        chillCopy.addSong(song1);
        chillCopy.addSong(song2);

        // 4. Print objects
        System.out.println("=== ARTISTS ===");
        System.out.println(artist1);
        System.out.println(artist2);

        System.out.println("\n=== SONGS ===");
        System.out.println(song1);
        System.out.println(song2);
        song2.play();

        System.out.println("\n=== PLAYLISTS ===");
        System.out.println(chillPlaylist);
        System.out.println(workoutPlaylist);

        // 5. Compare objects
        System.out.println("\n=== == vs equals ===");
        System.out.println("artist1 == artist3: " + (artist1 == artist3));
        System.out.println("artist1.equals(artist3): " + artist1.equals(artist3));
        System.out.println("artist1.hashCode() == artist3.hashCode(): "
                + (artist1.hashCode() == artist3.hashCode()));
        System.out.println("artist1.equals(artist2): " + artist1.equals(artist2));

        System.out.println("\n=== COMPARING SONGS ===");
        System.out.println("song1.equals(song4): " + song1.equals(song4));
        System.out.println("song1.equals(song2): " + song1.equals(song2));

        System.out.println("\n=== COMPARING PLAYLISTS ===");
        System.out.println("chillPlaylist.equals(workoutPlaylist): " + chillPlaylist.equals(workoutPlaylist));
        System.out.println("chillPlaylist.equals(chillCopy): " + chillPlaylist.equals(chillCopy));

        System.out.println("\n=== POPULARITY AND LENGTH ===");
        if (artist2.isMorePopularThan(artist1)) {
            System.out.println(artist2.getName() + " has more monthly listeners than " + artist1.getName());
        } else {
            System.out.println(artist2.getName() + " does not have more monthly listeners than " + artist1.getName());
        }

        if (song1.getDurationSeconds() > song2.getDurationSeconds()) {
            System.out.println("\"" + song1.getTitle() + "\" is longer than \"" + song2.getTitle() + "\"");
        } else {
            System.out.println("\"" + song1.getTitle() + "\" is not longer than \"" + song2.getTitle() + "\"");
        }

        // 6. Remove a song
        System.out.println("\n=== REMOVE SONG ===");
        workoutPlaylist.removeSong(song2);
        System.out.println(workoutPlaylist);
    }
}