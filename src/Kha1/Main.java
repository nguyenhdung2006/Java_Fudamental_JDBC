package Kha1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final ArrayList<Movie> movies = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static int autoId = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MOVIE MANAGEMENT =====");
            System.out.println("1. Add movie");
            System.out.println("2. List movies");
            System.out.println("3. Update movie");
            System.out.println("4. Delete movie");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addMovie();
                        break;
                    case 2:
                        listMovies();
                        break;
                    case 3:
                        updateMovie();
                        break;
                    case 4:
                        deleteMovie();
                        break;
                    case 0:
                        System.out.println("Exit program.");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    private static void addMovie() {
        try {
            String title = inputRequired("Enter title: ");
            String director = inputRequired("Enter director: ");
            int year = inputInt("Enter year: ");

            movies.add(new Movie(autoId++, title, director, year));
            System.out.println("Movie added successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void listMovies() {
        if (movies.isEmpty()) {
            System.out.println("No movies found.");
            return;
        }

        System.out.println("===== MOVIE LIST =====");
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }

    private static void updateMovie() {
        try {
            int id = inputInt("Enter movie ID to update: ");
            Movie movie = findMovieById(id);

            if (movie == null) {
                System.out.println("Movie not found.");
                return;
            }

            String title = inputRequired("Enter new title: ");
            String director = inputRequired("Enter new director: ");
            int year = inputInt("Enter new year: ");

            movie.setTitle(title);
            movie.setDirector(director);
            movie.setYear(year);

            System.out.println("Movie updated successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteMovie() {
        try {
            int id = inputInt("Enter movie ID to delete: ");
            Movie movie = findMovieById(id);

            if (movie == null) {
                System.out.println("Movie not found.");
                return;
            }

            movies.remove(movie);
            System.out.println("Movie deleted successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static Movie findMovieById(int id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    private static String inputRequired(String message) {
        System.out.print(message);
        String value = scanner.nextLine().trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be empty.");
        }

        return value;
    }

    private static int inputInt(String message) {
        System.out.print(message);

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Value must be an integer.");
        }
    }
}