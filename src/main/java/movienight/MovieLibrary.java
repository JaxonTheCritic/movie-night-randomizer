package movienight;

import java.util.ArrayList;
import java.util.Random;

public class MovieLibrary {

    private ArrayList<Movie> movies;

    public MovieLibrary() {

        movies = new ArrayList<Movie>();

        movies.add(new Movie("The Thing", "Horror", 109));
        movies.add(new Movie("Halloween", "Horror", 91));

        movies.add(new Movie("Airplane!", "Comedy", 88));
        movies.add(new Movie("Hot Fuzz", "Comedy", 121));

        movies.add(new Movie("Die Hard", "Action", 132));
        movies.add(new Movie("Mad Max: Fury Road", "Action", 120));

        movies.add(new Movie("The Matrix", "Sci-Fi", 136));
        movies.add(new Movie("Back to the Future", "Sci-Fi", 116));
    }

    public ArrayList<Movie> filterMovies(String genre, int maxRuntime) {

        ArrayList<Movie> results = new ArrayList<Movie>();

        for (Movie movie : movies) {

            boolean genreMatches =
                    genre.equalsIgnoreCase("Anything")
                    || movie.getGenre().equalsIgnoreCase(genre);

            boolean runtimeMatches =
                    maxRuntime <= 0
                    || movie.getRuntime() <= maxRuntime;

            if (genreMatches && runtimeMatches) {
                results.add(movie);
            }
        }

        return results;
    }

    public Movie chooseRandomMovie(ArrayList<Movie> choices) {

        if (choices.isEmpty()) {
            return null;
        }

        Random random = new Random();

        return choices.get(
                random.nextInt(choices.size())
        );
    }
}