import java.util.ArrayList;
import java.util.List;

class Movie {
    private String title;
    private String director;
    private List<String> actors;
    private List<String> reviews;

    // Constructor
    public Movie(String title, String director, List<String> actors) {
        this.title = title;
        this.director = director;
        this.actors = new ArrayList<>(actors);
        this.reviews = new ArrayList<>();
    }

    // Method to add a review
    public void addReview(String review) {
        reviews.add(review);
        System.out.println("Review added: " + review);
    }

    // Method to get all reviews
    public List<String> getReviews() {
        return new ArrayList<>(reviews);
    }

    // Print movie details
    public void printMovie() {
        System.out.println("Title: " + title);
        System.out.println("Director: " + director);
        System.out.println("Actors: " + actors);
        System.out.println("Reviews: " + reviews);
    }

    public static void main(String[] args) {
        List<String> actorList = new ArrayList<>();
        actorList.add("Robert Downey Jr.");
        actorList.add("Chris Evans");
        actorList.add("Scarlett Johansson");

        Movie movie = new Movie("The Avengers", "Joss Whedon", actorList);

        movie.addReview("Amazing movie! Action packed.");
        movie.addReview("Great performances by the cast.");

        movie.printMovie();

        System.out.println("All reviews:");
        for (String review : movie.getReviews()) {
            System.out.println("- " + review);
        }
    }
}