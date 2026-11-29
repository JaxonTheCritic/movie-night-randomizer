package movienight;

public class Movie {

    private String title;
    private String genre;
    private int runtime;

    public Movie(String title, String genre, int runtime) {
        this.title = title;
        this.genre = genre;
        this.runtime = runtime;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getRuntime() {
        return runtime;
    }

    @Override
    public String toString() {
        return title + " - " + genre + " - " + runtime + " minutes";
    }
}