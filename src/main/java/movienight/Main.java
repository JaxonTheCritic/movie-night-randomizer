package movienight;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Runs the Movie Night Randomizer program.
 */
public class Main {

    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        MovieLibrary library = new MovieLibrary();

        String genre;
        int maxRuntime;

        ArrayList<Movie> choices;
        Movie selectedMovie;

        System.out.println("MOVIE NIGHT RANDOMIZER");
        System.out.println();

        System.out.println("Genres:");
        System.out.println("Horror");
        System.out.println("Comedy");
        System.out.println("Action");
        System.out.println("Sci-Fi");
        System.out.println("Anything");
        System.out.println();

        System.out.print("Choose a genre: ");
        genre = scnr.nextLine();

        System.out.print(
                "Maximum runtime in minutes (enter 0 for no limit): "
        );

        maxRuntime = scnr.nextInt();

        choices = library.filterMovies(
                genre,
                maxRuntime
        );

        selectedMovie =
                library.chooseRandomMovie(choices);

        System.out.println();

        if (selectedMovie == null) {

            System.out.println(
                    "No movies match your choices."
            );

        } else {

            System.out.println(
                    "Tonight you should watch:"
            );

            System.out.println(selectedMovie);
        }

        scnr.close();
    }
}