public class Artist {
    private String name;
    private String genre;
    private long monthlyListeners;

    public Artist(String name, String genre, long monthlyListeners) {
        setName(name);
        setGenre(genre);
        setMonthlyListeners(monthlyListeners);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Artist name must not be null");
        }
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null) {
            throw new IllegalArgumentException("Genre must not be null");
        }
        this.genre = genre;
    }

    public long getMonthlyListeners() {
        return monthlyListeners;
    }

    public void setMonthlyListeners(long monthlyListeners) {
        if (monthlyListeners < 0) {
            throw new IllegalArgumentException("Monthly listeners must not be negative");
        }
        this.monthlyListeners = monthlyListeners;
    }

    public boolean isMorePopularThan(Artist other) {
        return this.monthlyListeners > other.monthlyListeners;
    }

    @Override
    public String toString() {
        return "Artist{name='" + name + "', genre='" + genre
                + "', monthlyListeners=" + monthlyListeners + "}";
    }

    // Artists are equal if name and genre are the same
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Artist)) {
            return false;
        }
        Artist other = (Artist) o;
        return this.name.equals(other.name) && this.genre.equals(other.genre);
    }

    // Equal objects must have equal hash codes, so we use the same fields as in equals
    @Override
    public int hashCode() {
        return name.hashCode() + genre.hashCode();
    }
}