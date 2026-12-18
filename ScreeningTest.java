//import packages
package test; /* test package */

import cinema.Movie; /* import movie class */
import cinema.Screening; /* import screening class */

//JUnit assertion methods
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ScreeningTest {
    //TC-SCR-001: Verify Screening object creation
    @Test
    public void testScreeningCreation() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] seats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", seats); /* create a screening object using the constructor */

        assertSame(movie, screening.getMovie()); /* check that correct Movie object is returned */
        assertEquals("13/12/2026", screening.getScreeningDate()); /* check the screening date */
        assertEquals("18:00", screening.getScreeningTime()); /* check the screening date */
        assertArrayEquals(seats, screening.getAvailableSeats()); /* check that the available seats match the original array */
    }

    //TC-SCR-002: Verify Screening setter methods
    @Test
    public void testScreeningSetters() {
        Movie originalMovie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */
        Movie updatedMovie = new Movie("Avengers: Doomsday", "Science Fiction", 12, "2h 45m");

        String[] originalSeats = {"A1", "A2", "A3", "A4"}; /* original available seats array */

        Screening screening = new Screening(originalMovie, "13/12/2026", "18:00", originalSeats); /* create a screening object using the constructor */

        String[] updatedSeats = {"B1", "B2", "B3", "B4"}; /* updated available seats array */

        //update the Screening object using setter methods
        screening.setMovie(updatedMovie);
        screening.setScreeningDate("17/12/2026");
        screening.setScreeningTime("10:00");
        screening.setAvailableSeats(updatedSeats);

        assertSame(updatedMovie, screening.getMovie()); /* check that the movie was updated */
        assertEquals("17/12/2026", screening.getScreeningDate()); /* check that screening date was updated */
        assertEquals("10:00", screening.getScreeningTime()); /* check that screening time was updated */
        assertArrayEquals(updatedSeats, screening.getAvailableSeats()); /* check that available seats was updated */
    }

    //TC-SCR-003: Verify available seats defensive copying
    @Test
    public void testAvailableSeatsDefensiveCopying() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] originalSeats = {"A1", "A2", "A3", "A4"}; /* original available seats array */

        Screening screening = new Screening(movie, "13/12/2026", "18:00", originalSeats); /* create a screening object using the constructor */

        //Test 1
        originalSeats[0] = "B1"; /* update the original array after creating the Screening object */
        assertArrayEquals(new String[] {"A1", "A2", "A3", "A4"}, screening.getAvailableSeats()); /* check that the Screenings internal seats remain unchanged */

        //Test 2
        String[] retrievedSeats = screening.getAvailableSeats(); /* modify the array returned by the getter */
        retrievedSeats[0] = "B2";
        assertArrayEquals(new String[] {"A1", "A2", "A3", "A4"}, screening.getAvailableSeats()); /* check that the Screenings internal seats remain unchanged */

        //Test 3
        String[] updatesdSeats = {"B1", "B2", "B3", "B4"}; /* modify the array given to the setter */
        screening.setAvailableSeats(updatesdSeats);
        updatesdSeats[0] = "C1"; /* modify the original replacement array */
        assertArrayEquals(new String[] {"B1", "B2", "B3", "B4"}, screening.getAvailableSeats()); /* check that the Screenings internal seats remain unchanged */
    }

    //TC-SCR-004: Verify Screening input validation
    @Test
    public void testScreeningInputValidation() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] seats = {"A1", "A2", "A3", "A4"}; /* available seats array */

        //Test 1
        assertThrows(IllegalArgumentException.class, () -> {
            new Screening(null, "13/12/2026", "18:00", seats); /* constructor rejects a null movie object */
        });

        //Test 2
        //check constructor rejects an empty or blank screening date
        assertThrows(IllegalArgumentException.class, () -> {
            new Screening(movie, "", "18:00", seats);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Screening(movie, " ", "18:00", seats);
        });

        //Test 3
        //check constructor rejects an empty or blank screening time
        assertThrows(IllegalArgumentException.class, () -> {
            new Screening(movie, "13/12/2026", "", seats);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Screening(movie, "13/12/2026", " ", seats);
        });

        //Test 4
        assertThrows(IllegalArgumentException.class, () -> {
            new Screening(movie, "13/12/2026", "18:00", null); /* constructor rejects a null available seats array */
        });

        Screening screening = new Screening(movie, "13/12/2026", "18:00", seats); /* valid Screening object for setter testing */

        //Test 5
        assertThrows(IllegalArgumentException.class, () -> {
            screening.setAvailableSeats(null); /* check setter rejects a null available seats array */
        });

        assertArrayEquals(new String[] {"A1", "A2", "A3", "A4"}, screening.getAvailableSeats()); /* check that original available seats remain unchanged */
    }

    //TC-SCR-005: Verify Screening boundary condition
    @Test
    public void testScreeningBoundaryConditions() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        //Test 1
        //create Screening with no available seats
        String[] noSeats = {}; /* no available seats */
        Screening emptyScreening = new Screening(movie, "13/12/2026", "18:00", noSeats);
        assertEquals(0, emptyScreening.getAvailableSeats().length); /* check that available seats array is empty */

        //Test 2
        //create Screening with one available seat
        String[] oneSeat = {"A1"}; /* one available seat */
        Screening oneSeatScreening = new Screening(movie, "13/12/2026", "18:00", oneSeat);
        assertEquals(1, oneSeatScreening.getAvailableSeats().length); /* check that available seats array only has one seat */
        assertArrayEquals(new String[] {"A1"}, oneSeatScreening.getAvailableSeats()); /* check the seat identifier */
    }
}
