//import packages
package test; /* test package */

import cinema.Movie; /* import movie class */
import cinema.Screening; /* import screening class */
import cinema.Booking; /* import booking class */

//JUnit assertion methods
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BookingTest {
    //TC-BKG-001: Verify Booking object creation
    @Test
    public void testBookingCreation() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        //Booking object
        String[] seatNumbers = {"A1", "A2"};
        Booking booking = new Booking("John Doe", 2, screening, seatNumbers);

        assertEquals("John Doe", booking.getCustomerName()); /* check that the  was stored correctly */
        assertEquals(2, booking.getNumberOfTickets()); /* check that the number of tickets was stored correctly */
        assertSame(screening, booking.getScreening()); /* check that the screening was stored correctly */
        assertArrayEquals(seatNumbers, booking.getSeatNumbers()); /* check that the seat numbers was stored correctly */
        
        //check that booking ID was generated
        assertNotNull(booking.getBookingID());
        assertFalse(booking.getBookingID().isBlank());
    }

    //TC-BKG-002: Verify Booking setter methods
    @Test
    public void testBookingSetters() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        //Booking object
        String[] originalSeats = {"A1", "A2"};
        Booking booking = new Booking("John Doe", 2, screening, originalSeats);
        String originalBookingID = booking.getBookingID(); /* store original booking ID */

        Screening updatedScreening = new Screening(movie, "17/12/2026", "10:00", availableSeats); /* create a second screening object using the constructor */

        //update booking info using the setters
        booking.setCustomerName("Jane Doe");
        booking.setNumberOfTickets(4);
        booking.setScreening(updatedScreening);
        booking.setSeatNumbers(new String[] {"B1", "B2", "B3", "B4"});

        assertEquals("Jane Doe", booking.getCustomerName()); /* check that the users name was updated */
        assertEquals(4, booking.getNumberOfTickets()); /* check that the number of tickets was updated */
        assertSame(updatedScreening, booking.getScreening()); /* check that the screening was updated */
        assertArrayEquals(new String[] {"B1", "B2", "B3", "B4"}, booking.getSeatNumbers()); /* check that seat numbers were updated */
        assertEquals(originalBookingID, booking.getBookingID()); /* check that booking ID was not changed */
    }

    //TC-BKG-003: Verify Booking defensive copying of seat numbers
    @Test
    public void testBookingSeatNumberDefensiveCopying() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        //Booking object
        String[] originalSeats = {"A1", "A2"};
        Booking booking = new Booking("John Doe", 2, screening, originalSeats);

        //Test 1
        originalSeats[0] = "B1"; /* change the original array after creating the booking */
        assertArrayEquals(new String[] {"A1", "A2"}, booking.getSeatNumbers()); /* check that bookings internal seats haven't changed */

        //Test 2
        String[] retrievedSeats = booking.getSeatNumbers(); /* retrieve seat numbers using the getter */
        retrievedSeats[0] = "B2"; /* change the returned array */
        assertArrayEquals(new String[] {"A1", "A2"}, booking.getSeatNumbers()); /* check that bookings internal seats haven't changed */

        //Test 3
        String[] updatedSeats = {"B1", "B2"}; /* create a new array to pass into the setter */
        booking.setSeatNumbers(updatedSeats); /* update bookings seat numbers */
        updatedSeats[0] = "C1"; /* change the original setter array */
        assertArrayEquals(new String[] {"B1", "B2"}, booking.getSeatNumbers()); /* check that bookings internal seats contain the copied values */
    }

    //TC-BKG-004: Verify Booking input validation
    @Test
    public void testBookingInputValidation() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        //test constructor validation for user name
        assertThrows(IllegalArgumentException.class, () -> {
            new Booking(null, 2, screening, new String[] {"A1", "A2"});
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Booking("", 2, screening, new String[] {"A1", "A2"});
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Booking(" ", 2, screening, new String[] {"A1", "A2"});
        });

        //test constructor validation for number of tickets
        assertThrows(IllegalArgumentException.class, () -> {
            new Booking("John Doe", 0, screening, new String[] {"A1", "A2"});
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Booking("John Doe", -1, screening, new String[] {"A1", "A2"});
        });

        //test constructor validation for Screening
        assertThrows(IllegalArgumentException.class, () -> {
            new Booking("John Doe", 2, null, new String[] {"A1", "A2"});
        });

        //test constructor validation for seat numbers
        assertThrows(IllegalArgumentException.class, () -> {
            new Booking("John Doe", 2, screening, null);
        });

        //create valid Booking for setter validation
        String[] originalSeats = {"A1", "A2"};
        Booking booking = new Booking("John Doe", 2, screening, new String[] {"A1", "A2"});

        //test setter validation for user name
        assertThrows(IllegalArgumentException.class, () -> {
            booking.setCustomerName(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            booking.setCustomerName("");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            booking.setCustomerName(" ");
        });

        //test setter validation for number of tickets
        assertThrows(IllegalArgumentException.class, () -> {
            booking.setNumberOfTickets(0);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            booking.setNumberOfTickets(-1);
        });

        //test setter validation for Screening
        assertThrows(IllegalArgumentException.class, () -> {
            booking.setScreening(null);
        });

        //test setter validation for seat numbers
        assertThrows(IllegalArgumentException.class, () -> {
            booking.setSeatNumbers(null);
        });

        //check that booking information is unchanged
        assertEquals("John Doe", booking.getCustomerName());
        assertEquals(2, booking.getNumberOfTickets());
        assertSame(screening, booking.getScreening());
        assertArrayEquals(originalSeats, booking.getSeatNumbers());
    }

    //TC-BKG-005: Verify Booking boundary condition
    @Test
    public void testBookingBoundaryConditions() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        //Test 1
        //Booking object with user name containing spaces and only 1 ticket
        Booking singleTicketBooking = new Booking("  John Doe   ", 1, screening, new String[] {"A1"});
        assertEquals("John Doe", singleTicketBooking.getCustomerName()); /* check customer name is trimmed */
        assertEquals(1, singleTicketBooking.getNumberOfTickets());
        assertArrayEquals(new String[] {"A1"}, singleTicketBooking.getSeatNumbers()); /* check seat was correctly stored */

        //Test 2
        //Booking object with empty seat numbers array
        Booking emptySeatsBooking = new Booking("John Doe", 1, screening, new String[] {});
        assertArrayEquals(new String[] {}, emptySeatsBooking.getSeatNumbers()); /* check that empty seat array was accepted */
    }

    //TC-BKG-006: Verify Booking information and receipt generation
    @Test
    public void testBookingInformationAndReceipt() {
        Movie movie = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m"); /* create Movie object using the constructor */

        String[] availableSeats = {"A1", "A2", "A3", "A4"};

        Screening screening = new Screening(movie, "13/12/2026", "18:00", availableSeats); /* create a screening object using the constructor */

        //Booking object
        String[] seatNumbers = {"A1", "A2"};
        Booking booking = new Booking("John Doe", 2, screening, seatNumbers);

        String bookingID = booking.getBookingID(); /* retrieve the generated Booking ID */

        //Test 1
        //Check the Booking ID display method
        String expectedBookingID = "Booking ID: " + bookingID;
        assertEquals(expectedBookingID, booking.generateBookingID());

        //Test 2
        //Check the Booking information display method
        String expectedBookingInfo = "Customer Name: John Doe\n" + "Movie Title: The Hunger Games: Sunrise On The Reaping\n" + "Number of Ticket(s): 2\n" + "Screening Date: 13/12/2026\n" + "Screening Time: 18:00\n" + "Seat Number(s): A1, A2";
        assertEquals(expectedBookingInfo, booking.displayBookingInfo());

        //Test 3
        //Check the complete Booking receipt
        String expectedReceipt = "Receipt for John Doe\n" + "Booking ID: " + bookingID +"\n" + expectedBookingInfo;
        assertEquals(expectedReceipt, booking.generateReceipt());
    }
}
