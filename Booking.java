//import packages
import java.util.Random; /* import random to generate booking ID */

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
        this.seatNumbers = seatNumbers;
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
    public void setSeatNumbers(String[] seatNumbers) {
        this.seatNumbers = seatNumbers;
    }
    public String[] getSeatNumbers() {
        return this.seatNumbers;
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

    //generate a unique booking ID for each booking
    public String generateBookingID() {
        Random ran = new Random();
        bookingID = ran.nextInt(1000000);
        return "Booking ID: " + bookingID;
    }

    //function to generate receipt for booking
    public String generateReceipt() {
        return "Receipt for " + this.customerName + "\n" + displayBookingInfo() + "\n" + generateBookingID();
    }
}
