package movienight;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MovieLibraryTest {

    @Test
    public void horrorFilterReturnsOnlyHorrorMovies() {

        MovieLibrary library =
                new MovieLibrary();

        ArrayList<Movie> movies =
                library.filterMovies("Horror", 0);

        assertEquals(2, movies.size());

        for (Movie movie : movies) {

            assertEquals(
                    "Horror",
                    movie.getGenre()
            );
        }
    }

    @Test
    public void runtimeFilterHonorsMaximumRuntime() {

        MovieLibrary library =
                new MovieLibrary();

        ArrayList<Movie> movies =
                library.filterMovies("Action", 120);

        assertEquals(1, movies.size());

        assertEquals(
                "Mad Max: Fury Road",
                movies.get(0).getTitle()
        );
    }

    @Test
    public void anythingGenreReturnsAllMovies() {

        MovieLibrary library =
                new MovieLibrary();

        ArrayList<Movie> movies =
                library.filterMovies("Anything", 0);

        assertEquals(8, movies.size());
    }
}