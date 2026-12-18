//import packages
package cinema;
import java.util.Arrays; /* import random to generate booking ID */
import java.util.Random; /* import array */

public class Booking {
    //variables
    private String customerName;
    private int numberOfTickets;
    private Screening screening; /* link Screening object, so data isn't duplicated */
    private String[] seatNumbers; /* array to store customers seat numbers */
    private final String bookingID; /* unique booking ID for each booking */
    /* made it final so that it cannot be changed after initialisation, final means that the variable can only be assigned once */

    //validate that a string is not empty or blank - implemented due to JUnit testing
    public void validateText(String value, String fieldName) {
        //check if the value is null or only contains whitespace
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }

    //constructor
    public Booking(String customerName, int numberOfTickets, Screening screening, String[] seatNumbers) {
        //validate users name - implemented due to JUnit testing
        validateText(customerName, "Customer name");

        //validate number of tickets - implemented due to JUnit testing
        if (numberOfTickets <= 0) {
            throw new IllegalArgumentException("Number of tickets must be greater than zero");
        }

        //validate that Screening object has been given - implemented due to JUnit testing
        if (screening == null) {
            throw new IllegalArgumentException("Screening cannot be null");
        }

        //validate that a seat numbers array has been given - implemented due to JUnit testing
        if (seatNumbers == null) {
            throw new IllegalArgumentException("Seat numbers cannot be null");
        }

        this.customerName = customerName.trim(); /* added a trim to remove any spaces - implemented due to JUnit testing */
        this.numberOfTickets = numberOfTickets;
        this.screening = screening;
        this.seatNumbers = Arrays.copyOf(seatNumbers, seatNumbers.length); /* creates a copy of seat numbers array to prevent data modification */

        //Booking ID
        String initials = generateUserInitials(); /* generate users initials for Booking ID */

        //create random object
        Random ran = new Random();
        String newBookingID; /* declare variable */

        //keep generating Booking ID until a unique one is found
        //do-while loop executes at least once, Booking ID needs to be generated at ;east once then check if it already exists
        do {
            int randomNumber = ran.nextInt(10000); /* generates random number between 0 and 9999 */

            //combine initials and random number to create Booking ID
            newBookingID = initials + randomNumber;
        //check if generated Booking ID already exists
        } while (CinemaDigitalArtifact.bookingIDExists(newBookingID));

        //store unique Booking ID
        this.bookingID = newBookingID;
    }

    //getters and setters
    //customer name
    public void setCustomerName(String customerName) {
        validateText(customerName, "Customer name");
        this.customerName = customerName.trim(); /* added a trim to remove any spaces - implemented due to JUnit testing */
    }
    public String getCustomerName() {
        return this.customerName;
    }

    //number of tickets
    public void setNumberOfTickets(int numberOfTickets) {
        //validate number of tickets - implemented due to JUnit testing
        if (numberOfTickets <= 0) {
            throw new IllegalArgumentException("Number of tickets must be greater than zero");
        }

        this.numberOfTickets = numberOfTickets;
    }
    public int getNumberOfTickets() {
        return this.numberOfTickets;
    }

    //screening
    public void setScreening(Screening screening) {
        //validate that Screening object has been given - implemented due to JUnit testing
        if (screening == null) {
            throw new IllegalArgumentException("Screening cannot be null");
        }

        this.screening = screening;
    }
    public Screening getScreening() {
        return this.screening;
    }

    //seat numbers
    //updates seat numbers using a copy of the original array
    public void setSeatNumbers(String[] seatNumbers) {
        //validate that seat numbers have been given - implemented due to JUnit testing - added this line to the getter instead of the setter, JUnit testing helped me reveal this
        if (seatNumbers == null) {
            throw new IllegalArgumentException("Screening cannot be null");
        }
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
    //don't need a setter as the booking ID is final
    public String getBookingID() {
        return this.bookingID;
    }

    //function to display booking information
    public String displayBookingInfo() {
        return "Customer Name: " + this.customerName + "\nMovie Title: " + this.screening.getMovie().getTitle() + "\nNumber of Ticket(s): " + this.numberOfTickets + "\nScreening Date: " + this.screening.getScreeningDate() + "\nScreening Time: " + this.screening.getScreeningTime() + "\nSeat Number(s): " + String.join(", ", this.seatNumbers); /* string join used to join strings together */
    }

    //return Booking ID that was generated in the constructor
    public String generateBookingID() {
        return "Booking ID: " + bookingID;
    }

    //generates users initials for their personalised booking ID
    public String generateUserInitials() {
        String trimmedName = customerName.trim(); /* remove white spaces from beginning and end of users name */
        String [] nameParts = trimmedName.split("\\s+"); /* split("\\s+") splits users name into separate words using spaces */
        String firstInitial = nameParts[0].substring(0, 1); /* get first letter of the users first name */
        /* nameParts[0] retrieves first name, substring(0, 1) extracts first letter */
        String surnameInitial = nameParts[nameParts.length - 1].substring(0, 1); /* get first letter of users surname */
        /* nameParts[nameParts.length - 1] retrieves surname, substring(0, 1) extracts first letter */

        //combine both initals and convert to uppercase
        return (firstInitial + surnameInitial).toUpperCase();
    }

    //function to generate receipt for booking
    public String generateReceipt() {
        return "Receipt for " + this.customerName + "\n" + generateBookingID() + "\n" + displayBookingInfo();
    }
}
