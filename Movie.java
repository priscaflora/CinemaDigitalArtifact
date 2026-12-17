//import packages
package cinema;

// Movie class to represent a movie with title, genre, and age rating
public class Movie {
    //variables
    private String title;
    private String genre;
    private int ageRating;
    private String duration;

    //validate that a string is not empty or blank
    public void validateText(String value, String fieldName) {
        //check if the value is null or only contains whitespace
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }

    //constructor
    public Movie(String title, String genre, int ageRating, String duration) {
        //validate that the fields are not empty or blank
        validateText(title, "Movie title");
        validateText(genre, "Movie genre");
        validateText(duration, "Movie duration");

        //check that age rating is not negative
        if (ageRating < 0) {
            throw new IllegalArgumentException("Age rating cannot be negative"); /* IllegalArgumentException is the Java exception used when a method or constructor receives an argument that is not allowed */
        }

        this.title = title;
        this.genre = genre;
        this.ageRating = ageRating;
        this.duration = duration;
    }

    //getters and setters
    //title
    public void setTitle(String title) {
        validateText(title, "Movie title");
        this.title = title;
    }
    public String getTitle() {
        return this.title;
    }

    //genre
    public void setGenre(String genre) {
        validateText(genre, "Movie genre");
        this.genre = genre;
    }
    public String getGenre() {
        return this.genre;
    }

    //age rating
    public void setAgeRating(int ageRating) {
        //check that age rating is not negative
        if (ageRating < 0) {
            throw new IllegalArgumentException("Age rating cannot be negative"); /* IllegalArgumentException is the Java exception used when a method or constructor receives an argument that is not allowed */
        }

        this.ageRating = ageRating;
    }
    public int getAgeRating() {
        return this.ageRating;
    }

    //duration
    public void setDuration(String duration) {
        validateText(duration, "Movie duration");
        this.duration = duration;
    }
    public String getDuration() {
        return this.duration;
    }

    //function to display movie information
    public String displayMovieInfo() {
        return "Movie Title: " + this.title + ", Genre: " + this.genre + ", Age Rating: " + this.ageRating + ", Duration: " + this.duration;
    }
}
