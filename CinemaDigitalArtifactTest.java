//import packages
package test; /* test package */

import cinema.Booking;
import cinema.CinemaDigitalArtifact; /* import cinema digital artifact class */
import cinema.Movie; /* import movie class */
import cinema.Screening; /* import screening class */
import cinema.payment.CardPayment;
import cinema.payment.CashPayment;
import cinema.payment.PaymentMethod;

import java.util.Scanner; /* import Scanner */
import java.util.ArrayList; /* import array list */
import java.util.Arrays; /* import array */
import java.util.HashSet; /* import hash set */

//file handling packages
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

//JUnit assertion methods
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CinemaDigitalArtifactTest {
    //TC-CIN-001: Verify payment confirmation input formatting
    @Test
    public void testInventoryCreation() {
        CinemaDigitalArtifact.getMovieInventory().clear(); /* reset movie inventory */
        CinemaDigitalArtifact.createMovies(); /* create the movie inventory */
        assertEquals(5, CinemaDigitalArtifact.getMovieInventory().size()); /* check that five movies have been created */

        CinemaDigitalArtifact.createScreenings(); /* create screening inventory */
        assertEquals(25, CinemaDigitalArtifact.getScreeningInventory().size()); /* check that 25 screening have been created */

        //check that each movie has five screenings
        //loop through every movie in the inventory
        for (Movie movie : CinemaDigitalArtifact.getMovieInventory()) {
            int screeningCount = 0; /* counter */

            //loop through each screening for the current movie
            for (Screening screening : CinemaDigitalArtifact.getScreeningInventory()) {
                if (screening.getMovie().equals(movie)) { /* if the screening has the same movie title increase counter */
                    screeningCount ++;
                }
            }

            assertEquals(5, screeningCount);
        }
    }

    //TC-CIN-002: Verify validated number input
    @Test
    public void testGetValidatedNumber() {
        CinemaDigitalArtifact.scanner = new Scanner("3\n0\n2\n6\n4\nhello\n5\n"); /* several valid and invalid inputs */

        //Test 1
        //check that a valid number is accepted
        assertEquals(3, CinemaDigitalArtifact.getValidatedNumber(1, 5)); /* 3 should be returned */

        //Test 2
        //check that a number below minimum is rejected - ignore 0
        assertEquals(2, CinemaDigitalArtifact.getValidatedNumber(1, 5)); /* 2 is valid and should be retuned */

        //Test 3
        //check number above maximum is rejected
        assertEquals(4, CinemaDigitalArtifact.getValidatedNumber(1, 5)); /* 4 is a valid number */

        //Test 4
        //check non-numeric input is rejected
        assertEquals(5, CinemaDigitalArtifact.getValidatedNumber(1, 5)); /* 5 is a valid number */
    }

    //TC-CIN-003: Verify validated yes/no input
    @Test
    public void testGetValidatedYesNo() {
        CinemaDigitalArtifact.scanner = new Scanner("yes\nno\nYES\nNO\n  yes   \n  no  \nmaybe\nyes\n");

        //Test 1
        assertEquals("yes", CinemaDigitalArtifact.getValidatedYesNo()); /* check lowercase yes is accepted*/

        //Test 2
        assertEquals("no", CinemaDigitalArtifact.getValidatedYesNo()); /* check lowercase no is accepted*/

        //Test 3
        assertEquals("YES", CinemaDigitalArtifact.getValidatedYesNo()); /* check uppercase YES is accepted*/

        //Test 4
        assertEquals("NO", CinemaDigitalArtifact.getValidatedYesNo()); /* check uppercase NO is accepted*/

        //Test 5
        assertEquals("yes", CinemaDigitalArtifact.getValidatedYesNo()); /* check surrounding spaces are removed */

        //Test 6
        assertEquals("no", CinemaDigitalArtifact.getValidatedYesNo()); /* check surrounding spaces are removed */

        //Test 7
        assertEquals("yes", CinemaDigitalArtifact.getValidatedYesNo()); /* check invalid input is rejected */
    }

    //TC-CIN-004: Verify available movie selection
    @Test
    public void testGetMovie() {
        //check if movie inventory is empty
        if (CinemaDigitalArtifact.getMovieInventory().isEmpty()) {
            CinemaDigitalArtifact.createMovies();
        }

        CinemaDigitalArtifact.scanner = new Scanner("2\n"); /* select the 2nd movie */
        ArrayList<Movie> movies = CinemaDigitalArtifact.getMovieInventory(); /* get copy of movie inventory */

        Movie expectedMovie = movies.get(1); /* store the 2nd movie */
        assertSame(expectedMovie, CinemaDigitalArtifact.getMovie()); /* check it returns the expected movie */
    }

    //TC-CIN-005: Verify screening selection
    @Test
    public void testGetScreening() {
        //check if movie or screening inventory is empty
        if (CinemaDigitalArtifact.getMovieInventory().isEmpty()) {
            CinemaDigitalArtifact.createMovies();
        }

        if (CinemaDigitalArtifact.getScreeningInventory().isEmpty()) {
            CinemaDigitalArtifact.createScreenings();
        }

        Movie selectedMovie = CinemaDigitalArtifact.getMovieInventory().get(0); /* get first movie */

        //find the screenings that belong to the movie
        Screening expectedScreening = null;

        for (Screening screening : CinemaDigitalArtifact.getScreeningInventory()) {
            if (screening.getMovie().equals(selectedMovie)) {
                expectedScreening = screening;
                break;
            }
        }

        CinemaDigitalArtifact.scanner = new Scanner("1\n"); /* select first screening */

        assertSame(expectedScreening, CinemaDigitalArtifact.getScreening(selectedMovie)); /* check expected screening is returned */
    }

    //TC-CIN-006: Verify ticket quantity validation
    @Test
    public void testGetNumberOfTickets() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        CinemaDigitalArtifact.scanner = new Scanner("0\n6\n3\n"); /* give invalid values followed by a valid, 0 is below minimum, 6 is above max */
        assertEquals(3, CinemaDigitalArtifact.getNumberOfTickets(screening)); /* check that it accepts 3 */
    }

    //TC-CIN-007: Verify booking total calculation
    @Test
    public void testCalcTotal() {
        double total = CinemaDigitalArtifact.calcTotal(3); /* calculate total price of 3 tickets */
        assertEquals(30.00, total, 0.001); /* check that 3 tickets at 10.00 each costs £30 */
    }

    //TC-CIN-008: Verify seat selection
    @Test
    public void testGetSeatNumbers() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        CinemaDigitalArtifact.scanner = new Scanner("B1\nA1\nA1\nA2\n"); /* invalid and valid seat selections */

        String[] selectedSeats = CinemaDigitalArtifact.getSeatNumbers(screening, 2); /* get 2 tickers and store seat numbers */

        assertArrayEquals(new String[] {"A1", "A2"}, selectedSeats); /* check that the 2 valid seat selections were selected */
    }

    //TC-CIN-009: Verify seat reservation
    @Test
    public void testReservedSeats() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        String[] selectedSeats = {"A1", "A2"}; /* seats that user booked */

        CinemaDigitalArtifact.reservedSeats(screening, selectedSeats); /* remove seats from screening */

        assertArrayEquals(new String[] {"A3", "A4"}, screening.getAvailableSeats()); /* check that the seats that weren't selected are available */

    }

    //TC-CIN-010: Verify payment method selection
    @Test
    public void testGetPaymentMethod() {
        CinemaDigitalArtifact.scanner = new Scanner("3\n1\n"); /* give an invalid option followed by a valid option */

        PaymentMethod cardPayment = CinemaDigitalArtifact.getPaymentMethod(); /* call the method and store returned payment method */

        assertInstanceOf(CardPayment.class, cardPayment); /* check that option 1 returns a card payment object */

        CinemaDigitalArtifact.scanner = new Scanner("3\n2\n"); /* give an invalid option followed by a valid option */

        PaymentMethod cashPayment = CinemaDigitalArtifact.getPaymentMethod(); /* call the method and store returned payment method */

        assertInstanceOf(CashPayment.class, cashPayment); /* check that option 2 returns a cash payment object */

        
    }

    //TC-CIN-011: Verify booking ID existence check
    @Test
    public void testBookingIDExists() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        Booking booking = new Booking("John Doe", 2, screening, new String[] {"A1", "A2"}); /* create a booking using the constructor */

        CinemaDigitalArtifact.addBookingToInventory(booking); /* add booking to inventory */
        assertTrue(CinemaDigitalArtifact.bookingIDExists(booking.getBookingID())); /* check that booking ID is recognised as existing */
        assertFalse(CinemaDigitalArtifact.bookingIDExists("Non existent ID")); /* check that ID is not in inventory */
    }

    //TC-CIN-012: Verify booking is saved to file
    @Test
    public void testSaveBookingToFile() throws IOException {
        File testFile = File.createTempFile("testBookings", ".csv"); /* temporary file */

        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        Booking booking = new Booking("John Doe", 2, screening, new String[] {"A1", "A2"}); /* create a booking using the constructor */

        //save booking to temp file using overload method
        CinemaDigitalArtifact.saveBookingToFile(booking, screening, testFile.getAbsolutePath());

        //read the saved information from the temp file
        String savedBooking = "";
        try (Scanner fileReader = new Scanner(testFile)) {
            while (fileReader.hasNextLine()) {
                savedBooking += fileReader.nextLine();
            }
        }

        //check file contains expected information
        assertTrue(savedBooking.contains(booking.getBookingID()));
        assertTrue(savedBooking.contains("John Doe"));
        assertTrue(savedBooking.contains("The Hunger Games: Sunrise On The Reaping"));
        assertTrue(savedBooking.contains("2"));
        assertTrue(savedBooking.contains("13/12/2026"));
        assertTrue(savedBooking.contains("18:00"));
        assertTrue(savedBooking.contains("A1 |A2"));

        assertTrue(testFile.delete()); /* delete temp file after testing */
    }

    //TC-CIN-013: Verify booking search from file
    @Test
    public void testReadBookingFromFile() throws IOException {
        File testFile = File.createTempFile("testBookings", ".csv"); /* temporary file */

        //add CSV heading so read method can skip it
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("Booking ID,Customer Name,Movie Title,Number of Tickets,Date,Time,Seats");
            writer.write(System.lineSeparator());
            writer.write("JD1234,John Doe,The Hunger Games: Sunrise On The Reaping,2,13/12/2026,18:00,A1 |A2");
        }

        //Test 1
        ArrayList<String> bookingIDResults = CinemaDigitalArtifact.readBookingFromFile("JD1234", true, testFile.getAbsolutePath()); /* search using the exact booking ID */
        //check correct booking was found
        assertEquals(1, bookingIDResults.size());
        assertTrue(bookingIDResults.get(0).contains("JD1234"));

        //Test 2
        ArrayList<String> customerResults = CinemaDigitalArtifact.readBookingFromFile("john doe", false, testFile.getAbsolutePath()); /* search using customer name with different capitalisation */
        //check that case insensitive search finds the booking
        assertEquals(1, customerResults.size());
        assertTrue(customerResults.get(0).contains("John Doe"));

        assertTrue(testFile.delete()); /* delete temp file */
    }

    //TC-CIN-014: Verify booking deletion from file
    @Test
    public void testDeleteBookingFromFile() throws IOException {
        File testFile = File.createTempFile("testBookings", ".csv"); /* temporary file */

        //add CSV heading so read method can skip it, and 2 bookings
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("BookingID,CustomerName,MovieTitle,NumberofTickets,Date,Time,Seats");
            writer.write(System.lineSeparator());
            writer.write("JD1234,John Doe,The Hunger Games: Sunrise On The Reaping,2,13/12/2026,18:00,A1 |A2");
            writer.write(System.lineSeparator());
            writer.write("LB5678,Lucy Brown,Dune,1,17/12/2026,10:00,B1");
        }

        //delete the first booking
        boolean result = CinemaDigitalArtifact.deleteBookingFromFile("JD1234", testFile.getAbsolutePath());
        assertTrue(result); /* check that method confirms booking was deleted */

        //read updated file to see which bookings remain
        StringBuilder remainingBookings = new StringBuilder();

        try (Scanner reader = new Scanner(testFile)) {
            while (reader.hasNextLine()) {
                remainingBookings.append(reader.nextLine());
            }
        }

        assertFalse(remainingBookings.toString().contains("JD1234")); /* check that booking has been removed */

        //check that other booking and header remains
        assertTrue(remainingBookings.toString().contains("LB5678"));
        assertTrue(remainingBookings.toString().contains("BookingID"));

        assertTrue(testFile.delete()); /* delete temp file */
    }

    //TC-CIN-015: Verify cancelled booking seats are restored
    @Test
    public void testRestoredSeats() {
        //check if movie or screening inventory is empty
        if (CinemaDigitalArtifact.getMovieInventory().isEmpty()) {
            CinemaDigitalArtifact.createMovies();
        }

        if (CinemaDigitalArtifact.getScreeningInventory().isEmpty()) {
            CinemaDigitalArtifact.createScreenings();
        }

        Screening screening = CinemaDigitalArtifact.getScreeningInventory().get(0); /* retrieve exsiting screening from inventory */
        String[] originalSeats = screening.getAvailableSeats(); /* store original available seats before restoring seats */

        //create booking information using screening details
        String selectedBooking = "JD1234,John Doe,"
            + screening.getMovie().getTitle()
            + ",2,"
            + screening.getScreeningDate()
            + ","
            + screening.getScreeningTime()
            + ",A1 |A2";

        CinemaDigitalArtifact.restoreSeats(selectedBooking); /* restore seats from cancelled booking */

        String[] restoredSeats = screening.getAvailableSeats(); /* retrieve updated available seats */

        //check that both cancelled seats have been restored
        assertTrue(Arrays.asList(restoredSeats).contains("A1"));
        assertTrue(Arrays.asList(restoredSeats).contains("A2"));

        //check that original available seats are still there
        for (String seat : originalSeats) {
            assertTrue(Arrays.asList(restoredSeats).contains(seat));
        }

        //check that restored seats haven't been duplicated
        assertEquals(restoredSeats.length, new HashSet<>(Arrays.asList(restoredSeats)).size());
    }

    //TC-CIN-016: Verify booking cancellation workflow
    @Test
    public void testCancelBooking() throws IOException {
        File testFile = File.createTempFile("testBookings", ".csv"); /* temporary file */

        //check if movie or screening inventory is empty
        if (CinemaDigitalArtifact.getMovieInventory().isEmpty()) {
            CinemaDigitalArtifact.createMovies();
        }

        if (CinemaDigitalArtifact.getScreeningInventory().isEmpty()) {
            CinemaDigitalArtifact.createScreenings();
        }

        Screening screening = CinemaDigitalArtifact.getScreeningInventory().get(0); /* retrieve exsiting screening from inventory */

        //retrieve 2 seats to use for test booking
        String [] originalSeats = screening.getAvailableSeats();
        String[] bookedSeats = {originalSeats[0], originalSeats[1]};

        Booking testBooking = new Booking("John Doe", 2, screening, bookedSeats); /* new booking */
        CinemaDigitalArtifact.addBookingToInventory(testBooking); /* add booking to cinema inventory */

        //remove the booked seats from screening, to simulate reserved seats
        ArrayList<String> remainingSeats = new ArrayList<>(Arrays.asList(originalSeats));

        for (String seat : bookedSeats) {
            remainingSeats.remove(seat);
        }

        screening.setAvailableSeats(remainingSeats.toArray(new String[0]));

        //write the booking information to temp csv file
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("Booking ID,Customer Name,Movie Title,Number of Tickets,Date,Time,Seats");
            writer.write(System.lineSeparator());
            writer.write(testBooking.getBookingID() + ","
                + testBooking.getCustomerName() + ","
                + screening.getMovie().getTitle() + ","
                + testBooking.getNumberOfTickets() + ","
                + screening.getScreeningDate() + ","
                + screening.getScreeningTime() + ","
                + String.join(" |", bookedSeats));
        }

        CinemaDigitalArtifact.scanner = new Scanner("yes\nyes\n" + testBooking.getBookingID() + "\nyes\nyes\n"); /* answers to cancel booking */
        CinemaDigitalArtifact.cancelBooking(testFile.getAbsolutePath()); /* run the canellation method */

        //read updated file to see which bookings remain
        StringBuilder remainingBookings = new StringBuilder();

        try (Scanner reader = new Scanner(testFile)) {
            while (reader.hasNextLine()) {
                remainingBookings.append(reader.nextLine());
            }
        }

        assertFalse(remainingBookings.toString().contains(testBooking.getBookingID()));

        //check cancelled seats are restored
        String[] restoredSeats = screening.getAvailableSeats(); /* retrieve updated available seats */

        //check that original available seats are still there
        for (String seat : bookedSeats) {
            assertTrue(Arrays.asList(restoredSeats).contains(seat));
        }

        //check that booking has been removed from inventory
        assertFalse(CinemaDigitalArtifact.getBookingInventory().stream().anyMatch(booking -> booking.getBookingID().equals(testBooking.getBookingID())));

        assertTrue(testFile.delete());
    }
}
