package MovieSuggestion;

import java.util.ArrayList;

public class MovieWatchlist {
    private ArrayList<Movie> movies;

    public MovieWatchlist() {
        movies = new ArrayList<>();
    }

    public void addMovie(String title, int rating) {
        if (rating < 1 || rating > 10) {
            System.out.println("Invalid rating");
            return;
        }
        for (Movie m : movies) if (m.title.equalsIgnoreCase(title)) {
            System.out.println("Movie already exists");
            return;
        }
        movies.add(new Movie(title, rating));
        System.out.println("Added: " + title);
    }

    public void updateRating(String title, int rating) {
        for (Movie m : movies) {
            if (m.title.equalsIgnoreCase(title)) {
                m.rating = rating;
                System.out.println("Updated rating for " + title);
                return;
            }
        }
        System.out.println("Movie not found");
    }

    public void removeMovie(String title) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).title.equalsIgnoreCase(title)) {
                movies.remove(i);
                System.out.println("Removed: " + title);
                return;
            }
        }
        System.out.println("Movie not found");
    }

    public void listTop(int minRating) {
        ArrayList<Movie> top = new ArrayList<>();
        for (Movie m : movies) if (m.rating >= minRating) top.add(m);
        System.out.println("Top movies (>= " + minRating + "): " + top);
    }

    public static void main(String[] args) {
        MovieWatchlist wl = new MovieWatchlist();
        wl.addMovie("Inception", 9);
        wl.addMovie("Avatar", 8);
        wl.addMovie("Inception", 7);
        wl.updateRating("Avatar", 9);
        wl.listTop(9);
        wl.removeMovie("Inception");
        wl.listTop(7);
    }
}
