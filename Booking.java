import java.util.Random;

public class Booking {
    //variables
    private String customerName;
    private Movie movie; /* link Movie object, so data isn't duplicated */
    private int numberOfTickets;
    private String bookingDate;
    private String bookingTime;
    private String[] seatNumbers; /* array to store multiple seat numbers */
    private int bookingID; /* unique booking ID for each booking */

    //constructor
    public Booking(String customerName, Movie movie, int numberOfTickets, String bookingDate, String bookingTime, String[] seatNumbers) {
        this.customerName = customerName;
        this.movie = movie;
        this.numberOfTickets = numberOfTickets;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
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

    //movie
    public void setMovie(Movie movie) {
        this.movie = movie;
    }
    public Movie getMovie() {
        return this.movie;
    }

    //number of tickets
    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }
    public int getNumberOfTickets() {
        return this.numberOfTickets;
    }

    //date
    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }
    public String getBookingDate() {
        return this.bookingDate;
    }

    //time
    public void setBookingTime(String bookingTime) {
        this.bookingTime = bookingTime;
    }
    public String getBookingTime() {
        return this.bookingTime;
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
        return "Customer Name: " + this.customerName + "\nMovie Title: " + this.movie.getTitle() + "\nNumber of Tickets: " + this.numberOfTickets + "\nBooking Date: " + this.bookingDate + "\nBooking Time: " + this.bookingTime + "\nSeat Numbers: " + String.join(", ", this.seatNumbers); /* string join used to join strings together */
    }

    //function to generate receipt for booking
    public String generateReceipt() {
        return "Receipt for " + this.customerName + "\n" + displayBookingInfo() + "\n" + generateBookingID();
    }

    //generate a unique booking ID for each booking
    public String generateBookingID() {
        Random ran = new Random();
        bookingID = ran.nextInt(1000000);
        return "Booking ID: " + bookingID;
    }
}
