public class Song {
    private String title;
    private Artist artist;
    private int durationSeconds;
    private long playCount;

    public Song(String title, Artist artist, int durationSeconds, long playCount) {
        setTitle(title);
        setArtist(artist);
        setDurationSeconds(durationSeconds);
        setPlayCount(playCount);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null) {
            throw new IllegalArgumentException("Title must not be null");
        }
        this.title = title;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        if (artist == null) {
            throw new IllegalArgumentException("Artist must not be null");
        }
        this.artist = artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(int durationSeconds) {
        if (durationSeconds <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.durationSeconds = durationSeconds;
    }

    public long getPlayCount() {
        return playCount;
    }

    public void setPlayCount(long playCount) {
        if (playCount < 0) {
            throw new IllegalArgumentException("Play count must not be negative");
        }
        this.playCount = playCount;
    }

    public void play() {
        playCount++;
        System.out.println("Now playing: \"" + title + "\" by " + artist.getName());
    }

    // Duration as m:ss (for example, 4:08)
    public String getFormattedDuration() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        if (seconds < 10) {
            return minutes + ":0" + seconds;
        } else {
            return minutes + ":" + seconds;
        }
    }

    @Override
    public String toString() {
        return "Song{title='" + title + "', artist=" + artist.getName()
                + ", duration=" + getFormattedDuration()
                + ", plays=" + playCount + "}";
    }

    // Songs are equal if title, artist and duration are the same
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Song)) {
            return false;
        }
        Song other = (Song) o;
        return this.title.equals(other.title)
                && this.artist.equals(other.artist)
                && this.durationSeconds == other.durationSeconds;
    }

    @Override
    public int hashCode() {
        return title.hashCode() + artist.hashCode() + durationSeconds;
    }
}