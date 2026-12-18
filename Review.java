public class Review {

    int reviewId;
    Customer customer;
    Movie movie;
    double rating;
    String comment;

    // Constructor
    Review(int reviewId, Customer customer, Movie movie,
           double rating, String comment) {

        this.reviewId = reviewId;
        this.customer = customer;
        this.movie = movie;
        this.rating = rating;
        this.comment = comment;
    }

    // Display review details
    void displayReview() {

        System.out.println("Review ID: " + reviewId);
        System.out.println("Customer: " + customer.name);
        System.out.println("Movie: " + movie.movieName);
        System.out.println("Rating: " + rating + "/10");
        System.out.println("Comment: " + comment);
    }
}