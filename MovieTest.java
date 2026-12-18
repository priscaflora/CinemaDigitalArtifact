//import packages
package test; /* test package */

import cinema.Movie; /* import movie class */

//JUnit assertion methods
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MovieTest {
    //TC-MOV-001: Verify Movie object creation
    @Test
    public void testMovieCreation() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        //check that constructor has stored the correct information
        assertEquals("The Hunger Games: Sunrise On The Reaping", movie.getTitle());
        assertEquals("Action", movie.getGenre());
        assertEquals(12, movie.getAgeRating());
        assertEquals("2h 38m", movie.getDuration());
    }

    //TC-MOV-002: Verify Movie setter methods
    @Test
    public void testMovieSetters() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object with initial information */

        //call setters
        movie.setTitle("Avengers: Doomsday"); /* update movie title */
        movie.setGenre("Science Fiction"); /* update movie genre */
        movie.setAgeRating(13); /* update movie age rating, (supposed to be 12, but used 13 instead so we can test if it has actually changed) */
        movie.setDuration("2h 45m"); /* update movie duration */

        //check that all getter methods return the updated information
        assertEquals("Avengers: Doomsday", movie.getTitle());
        assertEquals("Science Fiction", movie.getGenre());
        assertEquals(13, movie.getAgeRating());
        assertEquals("2h 45m", movie.getDuration());
    }

    //TC-MOV-003: Verify Movie displayMovieInfo() method
    @Test
    public void testDisplayMovieInfo() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String actualResult = movie.displayMovieInfo(); /* call displayMovieInfo() and store the returned string */
        String expectedResult = "Movie Title: The Hunger Games: Sunrise On The Reaping, Genre: Action, Age Rating: 12, Duration: 2h 38m"; /* expected format */

        assertEquals(expectedResult, actualResult); /* check that the returned string equals expected result */
    }

    //TC-MOV-004: Verify Movie age rating boundary values
    @Test
    public void testMovieAgeRating() {
        Movie zeroRating = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 0, "2h 38m"); /* create Movie object with age rating 0 */

        assertEquals(0, zeroRating.getAgeRating()); /* check whether Movie object accepts age rating zero */

        //check that negative age rating thrown an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            new Movie("The Hunger Games: Sunrise On The Reaping", "Action", -1, "2h 38m"); /* create Movie object with age rating -1 */
        });

        Movie validMovie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object valid with age rating */

        //check that setting a negative age rating throws an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            validMovie.setAgeRating(-1);
        });

        assertEquals(12, validMovie.getAgeRating()); /* check that original age rating is unchanged */
    }

    //TC-MOV-005: Verify Movie input validation
    @Test
    public void testMovieInput() {
        //check that constructor rejects an empty or blank title
        assertThrows(IllegalArgumentException.class, () -> {
            new Movie("", "Action", 12, "2h 38m");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Movie(" ", "Action", 12, "2h 38m");
        });

        //check that constructor rejects an empty or blank genre
        assertThrows(IllegalArgumentException.class, () -> {
            new Movie("The Hunger Games: Sunrise On The Reaping", "", 12, "2h 38m");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Movie("The Hunger Games: Sunrise On The Reaping", " ", 12, "2h 38m");
        });

        //check that constructor rejects an empty or blank duration
        assertThrows(IllegalArgumentException.class, () -> {
            new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, " ");
        });

        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        //check that the title setter rejects empty and blank values
        assertThrows(IllegalArgumentException.class, () -> {
            movie.setTitle("");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            movie.setTitle(" ");
        });

        //check that the genre setter rejects empty and blank values
        assertThrows(IllegalArgumentException.class, () -> {
            movie.setGenre("");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            movie.setGenre(" ");
        });

        //check that the duration setter rejects empty and blank values
        assertThrows(IllegalArgumentException.class, () -> {
            movie.setDuration("");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            movie.setDuration(" ");
        });

        //verify that the rejected values haven't changed the original values
        assertEquals("The Hunger Games: Sunrise On The Reaping", movie.getTitle());
        assertEquals("Action", movie.getGenre());
        assertEquals("2h 38m", movie.getDuration());
    }
}
