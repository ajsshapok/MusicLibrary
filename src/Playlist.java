import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String name;
    private String creator;
    private List<Song> songs;

    public Playlist(String name, String creator) {
        setName(name);
        setCreator(creator);
        this.songs = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Playlist name must not be null");
        }
        this.name = name;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        if (creator == null) {
            throw new IllegalArgumentException("Creator must not be null");
        }
        this.creator = creator;
    }

    // Returns a COPY, so outside code cannot change our inner list
    public List<Song> getSongs() {
        return new ArrayList<>(songs);
    }

    // Stores a COPY of the given list
    public void setSongs(List<Song> newSongs) {
        if (newSongs == null) {
            throw new IllegalArgumentException("Songs list must not be null");
        }
        this.songs = new ArrayList<>(newSongs);
    }

    public void addSong(Song song) {
        if (song == null) {
            throw new IllegalArgumentException("Song must not be null");
        }
        songs.add(song);
    }

    public void removeSong(Song song) {
        songs.remove(song);
    }

    public int getTotalDurationSeconds() {
        int total = 0;
        for (int i = 0; i < songs.size(); i++) {
            total = total + songs.get(i).getDurationSeconds();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Playlist{name='" + name + "', creator='" + creator
                + "', songsCount=" + songs.size()
                + ", totalDurationSec=" + getTotalDurationSeconds() + "}";
    }

    // Playlists are equal if name, creator and songs (in the same order) are the same.
    // songs.equals(...) compares the lists element by element using Song.equals
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Playlist)) {
            return false;
        }
        Playlist other = (Playlist) o;
        return this.name.equals(other.name)
                && this.creator.equals(other.creator)
                && this.songs.equals(other.songs);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + creator.hashCode() + songs.hashCode();
    }
}