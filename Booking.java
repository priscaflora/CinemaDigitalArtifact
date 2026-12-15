//import packages
import java.util.Arrays; /* import random to generate booking ID */
import java.util.Random; /* import array */

public class Booking {
    //variables
    private String customerName;
    private int numberOfTickets;
    private Screening screening; /* link Screening object, so data isn't duplicated */
    private String[] seatNumbers; /* array to store customers seat numbers */
    private int bookingID; /* unique booking ID for each booking */

    //constructor
    public Booking(String customerName, int numberOfTickets, Screening screening, String[] seatNumbers) {
        this.customerName = customerName;
        this.numberOfTickets = numberOfTickets;
        this.screening = screening;
        this.seatNumbers = Arrays.copyOf(seatNumbers, seatNumbers.length); /* creates a copy of seat numbers array to prevent data modification */

        //generate Booking ID when the booking object is created
        Random ran = new Random();
        this.bookingID = ran.nextInt(10000); /* generates random number between 0 and 9999 */
    }

    //getters and setters
    //customer name
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public String getCustomerName() {
        return this.customerName;
    }

    //number of tickets
    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }
    public int getNumberOfTickets() {
        return this.numberOfTickets;
    }

    //screening
    public void setScreening(Screening screening) {
        this.screening = screening;
    }
    public Screening getScreening() {
        return this.screening;
    }

    //seat numbers
    //updates seat numbers using a copy of the original array
    public void setSeatNumbers(String[] seatNumbers) {
        this.seatNumbers = Arrays.copyOf(seatNumbers, seatNumbers.length);
        /* .length to tell java how many elements the array contains */
    }
    //returns a copy of the seat numbers array, prevents modification
    public String[] getSeatNumbers() {
        return Arrays.copyOf(this.seatNumbers, this.seatNumbers.length);
        /* Arrays.copyOf, creates a new array containing the same seat numbers */
        /* any changes made to the returned array won't directly affect the screening objects internal array */
        /* .length to tell java how many elements the array contains */
    }

    //booking ID
    public void setBookingID(int bookingID) {
        this.bookingID = bookingID;
    }
    public int getBookingID() {
        return this.bookingID;
    }

    //function to display booking information
    public String displayBookingInfo() {
        return "Customer Name: " + this.customerName + "\nMovie Title: " + this.screening.getMovie().getTitle() + "\nNumber of Ticket(s): " + this.numberOfTickets + "\nBooking Date: " + this.screening.getScreeningDate() + "\nBooking Time: " + this.screening.getScreeningTime() + "\nSeat Number(s): " + String.join(", ", this.seatNumbers); /* string join used to join strings together */
    }

    //return Booking ID that was generated in the constructor
    public String generateBookingID() {
        return "Booking ID: " + bookingID;
    }

    //function to generate receipt for booking
    public String generateReceipt() {
        return "Receipt for " + this.customerName + "\n" + generateBookingID() + "\n" + displayBookingInfo();
    }
}
