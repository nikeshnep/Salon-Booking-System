package model;

import java.util.List;

public class ReviewSummary {
    private double averageRating;
    private List<Review> reviews;

    // Constructor
    public ReviewSummary(double averageRating, List<Review> reviews) {
        this.averageRating = averageRating;
        this.reviews = reviews;
    }

    // Getters and Setters
    public double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
}
