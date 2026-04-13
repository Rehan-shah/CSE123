import java.util.*;

/**
 * Rehan Shah
 * 09/26/2025
 * CSE 123
 * C0: Search Engine
 * TA: Deng,Ryan
 */

// This class represents a book as a type of media item. It stores the book's
// title, list of authors,
// collection of user ratings, and textual content. Instances can accumulate
// ratings, compute average
class Book implements Media, Comparable<Book> {
    private String title;
    private List<String> authors;
    private List<Integer> scores;
    private List<String> content;

    // Behavior:
    // - Initializes a new Book instance
    // Parameters:
    // - title: the title of the book
    // - authors: the list of authors for the book
    // - content: Scanner class with book's content
    public Book(String title, List<String> authors, Scanner content) {
        this.title = title;
        this.authors = authors;
        this.scores = new ArrayList<>();
        List<String> doc = new ArrayList<>();
        while (content.hasNext()) {
            doc.add(content.next());
        }
        this.content = doc;
    }

    // Behavior:
    // - gets the book's title
    // Returns:
    // - String: the book's title
    public String getTitle() {
        return this.title;
    }

    // Behavior:
    // - Retrieves the list of authors for the book.
    // Returns:
    // - List<String>: the list of authors
    public List<String> getArtists() {
        return authors;
    }

    // Behavior:
    // - Adds a new user rating score to the book's collection of ratings.
    // Parameters:
    // - score: the rating score to add
    public void addRating(int score) {
        scores.add(score);
    }

    // Behavior:
    // - Retrieves the total number of ratings accumulated for the book.
    // Returns:
    // - int: the count of ratings
    public int getNumRatings() {
        return scores.size();
    }

    // Behavior:
    // - Computes and returns the average rating of the book based on all
    // accumulated scores.
    // Returns:
    // - double: the average rating (0.0 if no ratings exist)
    public double getAverageRating() {
        if (getNumRatings() == 0) {
            return 0.0;
        }

        int score_sum = 0;
        for (int score : scores) {
            score_sum += score;
        }

        return score_sum / (double) getNumRatings();
    }

    // Behavior:
    // - Retrieves the content of the book as a list of strings.
    // Returns:
    // - List<String>: the book's content words
    public List<String> getContent() {
        return content;
    }

    @Override
    /**
     * Behavior: Produces a readable string representation of this media.
     * If the media has no user feedback, the format is:
     * "<title> by [<artists>]"
     * If the media has user feedback, the format is:
     * "<title> by [<artists>]: <overall score> (<feedback count> ratings)"
     * The overall score is rounded to at most two decimal places.
     *
     * Returns: The formatted string representation.
     */
    public String toString() {
        String result = String.format("%s by %s", title, authors);
        int numRatings = getNumRatings();
        if (numRatings > 0) {
            result += String.format(": %.2f (%d ratings)", getAverageRating(), numRatings);
        }
        return result;
    }

    @Override
    /**
     * Behavior:
     * - Sorts by average rating (higher first). If averages differ, the number of
     * ratings is ignored.
     * - If averages are equal, the book with more ratings comes first.
     * - If both are equal, the books are treated as equal.
     *
     * Returns:
     * - int: negative if this < other, zero if equal, positive if this > other
     * (per Comparable contract)
     *
     * Parameters:
     * - other: the book to compare against
     */
    public int compareTo(Book other) {
        if (this.getAverageRating() != other.getAverageRating()) {
            return Double.compare(other.getAverageRating(), this.getAverageRating());
        }

        if (this.getNumRatings() != other.getNumRatings()) {
            return other.getNumRatings() - this.getNumRatings();

        }

        return 0;
    }
}
