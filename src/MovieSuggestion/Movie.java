package MovieSuggestion;
class Movie {
    String title;
    int rating;

    Movie(String title, int rating) {
        this.title = title;
        this.rating = rating;
    }

    public String toString() {
        return title + " (" + rating + "/10)";
    }
}
