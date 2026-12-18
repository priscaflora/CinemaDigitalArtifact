//import packages
package cinema;
import cinema.payment.PaymentMethod;
import cinema.payment.CardPayment;
import cinema.payment.CashPayment;

import java.util.Scanner; /* import scanner to read user input */

import java.util.ArrayList; /* import array list to store objects */
import java.util.Arrays; /* import array */

//file handling packages
import java.io.File;
import java.io.FileWriter; /* import file writer to write to booking.csv */
import java.io.IOException;

public class CinemaDigitalArtifact {
    //create object scanner to be read by all methods in the class
    public static Scanner scanner = new Scanner(System.in); /* scanner must be static to be accessed by all methods and public to be accessed by the testing class*/

    //array lists
    static ArrayList<Movie> movieInventory = new ArrayList<Movie>(); /* array list must be static to be accessed by all methods */
    static ArrayList<Booking> bookingInventory = new ArrayList<Booking>(); /* array list must be static to be accessed by all methods */
    static ArrayList<Screening> screeningInventory = new ArrayList<Screening>(); /* array list must be static to be accessed by all methods */

    //cinema ticket price
    private static final double TICKET_PRICE = 10.00; /* final so value can't be changed */
    /* UPPER_SNAKE_CASE as this is a constant */

    //main method to run the cinema digital artifact program
    public static void main(String[] args) {
        //create movie inventory
        createMovies();

        //create screenings for each movie
        createScreenings();

        //load existing bookings and reserve their seats
        loadBookingsFromFile();

        //call the cinemaMenu method to display the menu and handle user input
        cinemaMenu();
    }

    //method to create movies and add them to the movie inventory
    public static void createMovies() {
        //create movie objects before calling the cinemaMenu method
        Movie movie1 = new Movie("The Hunger Games: Sunrise On The Reaping", "Action", 12, "2h 38m");
        Movie movie2 = new Movie("Avengers: Doomsday", "Science Fiction", 12, "2h 45m");
        Movie movie3 = new Movie("The Dark Knight", "Thriller", 12, "2h 32m");
        Movie movie4 = new Movie("Dune: Part Three", "Action", 13, "2h 30m");
        Movie movie5 = new Movie("The Odyssey", "Adventure", 15, "2h 52m");
        //add movie objects to the array list
        movieInventory.add(movie1);
        movieInventory.add(movie2);
        movieInventory.add(movie3);
        movieInventory.add(movie4);
        movieInventory.add(movie5);
    }

    //method to create screenings for every movie in the inventory
    public static void createScreenings() {
        //store the screening dates in an array
        String[] screeningDates = {
            "13/12/2026",
            "17/12/2026",
            "02/01/2027",
            "05/01/2027",
            "14/02/2027"
        };

        //store screening times in an array
        String[] screeningTimes = {
            "18:00",
            "10:00",
            "18:00",
            "15:00",
            "20:00"
        };

        //store the available seats in a 2D array
        String[][] seatLayout = { /* 2D array to store multiple arrays, as each date has its own seat layout */
            {"A1", "A2", "A8", "A9", "A10", "B11", "B12", "B13", "B14", "B15", "C4", "C5", "C6", "C7", "C8"},
            {"A1", "A2", "A3", "A4", "A5", "B1", "B2", "B3", "B4", "B5", "C1", "C2", "C3", "C4", "C5"},
            {"B1", "B2", "B3", "B4", "B5", "C1", "C2", "C3", "C4", "C5", "D1", "D2", "D3", "D4", "D5"},
            {"D6", "D7", "D8", "D14", "D15", "E1", "E2", "E3", "E14", "E15", "F4", "F12", "F13", "F14", "F15"},
            {"A1", "A2", "A13", "A14", "B5", "B6", "C2", "C3", "D4", "D5", "E1", "E2", "F9", "F10", "F11"}
        };

        //check that all the screening arrays contain the same number of entries
        if (screeningDates.length != screeningTimes.length || screeningDates.length != seatLayout.length) {
            System.out.println("Error: Screening information is incomplete");
            return;
        }

        //for loop to loop through movie inventory
        for (Movie movie : movieInventory) {
            //create screenings for the current movie for each date in the array
            for (int i = 0; i < screeningDates.length; i++) {
                //create a screening using the information at the current index
                Screening screening = new Screening(movie, screeningDates[i], screeningTimes[i], seatLayout[i]);

                screeningInventory.add(screening); /* add screening to screening inventory */
            }
        }
    }

    //method to load all existing bookings from bookings.csv
    public static void loadBookingsFromFile() {
        File myBookings = new File("C:\\Users\\flora\\OneDrive - MMU\\Digital & Technology Solutions Degree Apprenticeship\\Lab\\6G4Z0044 - Introduction to Programming\\Digital Artifact - Assignment\\bookings.csv");
        /* tells java which file to read to */

        try (Scanner bookingsReader = new Scanner(myBookings)) { /* try-with resource to automatically close scanner after reading */
            //skip the headings in bookings.csv
            if (bookingsReader.hasNextLine()) {
                bookingsReader.nextLine();
            }

            //while loop to read each booking record in the file
            while (bookingsReader.hasNextLine()) {
                String bookingDetails = bookingsReader.nextLine();
                String[] bookingInfo = bookingDetails.split(","); /* store the booking information in an array, splits each booking into its separate fields */

                //skip blank lines in bookings.csv so an array is not produced with no usable fields
                if (bookingDetails.trim().isEmpty()) {
                    continue; /* tells java to skip the rest of current loop and move onto to next line in the csv file */
                }

                //extract movie title, screening date, screening time
                String movieTitle = bookingInfo[2].trim();
                String screeningDate = bookingInfo[4].trim();
                String screeningTime = bookingInfo[5].trim();

                //for loop to loop through all screenings to find the matching screening
                for (Screening screening : screeningInventory) {
                    //check whether the movie, date and time match the saved booking
                    if (screening.getMovie().getTitle().equalsIgnoreCase(movieTitle) && screening.getScreeningDate().equals(screeningDate) && screening.getScreeningTime().equals(screeningTime)) {
                        //extract the booked seat numbers and turn it into a string so it can be passed in reserveSeats()
                        String[] bookedSeats = bookingInfo[6].split("\\s*\\|\\s*"); /* separates the seats whenever it finds '|' allowing for spaces around it */
                        /* bookingInfo[6] retrieves the seat numbers from bookings.csv */

                        //check if the bookings.csv contains all the fields
                        if (bookingInfo.length < 7) {
                            break;
                        }

                        reservedSeats(screening, bookedSeats); /* remove booked seats from the screenings available seats */
                        break; /* exit loop once the matching screening has been found */
                    }
                }
            }
        }
        catch (IOException e) {
            System.out.println("Unable to load existing bookings");
        }
    }

    //method to display the cinema menu
    public static void cinemaMenu() {
        int choice = 0; /* variable to store user's menu choice */
        boolean runningMenu = true; /* boolean variable to control the menu loop */
        while (runningMenu) { /* loop to keep the menu running until the user chooses to exit */
            //menu options
            System.out.println("Welcome to the Cinema Digital Artifact!");
            System.out.println("Let's get started... \nPlease select an option from the menu below:");
            System.out.println("1. View available movies");
            System.out.println("2. Book a ticket");
            System.out.println("3. Cancel a booking");
            System.out.println("4. Exit");
            System.out.println("Enter your choice (1-4): ");

            //get valid menu choice using the getValidatedNumber method
            choice = getValidatedNumber(1, 4); /* ensures that user cannot enter zero or negative number or a number above 4, only intger inputs allowed */

            //switch statement to handle the user's menu choice
            switch (choice) {
                case 1:
                    viewAvailableMovies(); /* calls method to view available movies */
                    break;
                case 2:
                    bookTicket(); /* calls method to book a ticket */
                    break;
                case 3:
                    cancelBooking(); /* calls method to cancel a booking */
                    break;
                case 4:
                    System.out.println("Thank you for using the Cinema Digital Artifact. Goodbye!");
                    runningMenu = false; /* loop ends */
                    break;
            }
        }
    }

    //reusable input validation method
    //instead of using an if validation method to handle input in each method independently
    public static int getValidatedNumber(int minimum, int maximum) {
        //while loop to keep asking user until they enter a valid number
        while (true) {
            String userInput = scanner.nextLine();

            try {
                int number = Integer.parseInt(userInput); /* convert string input into an integer */

                //check whether the number is within the range
                if (number >= minimum && number <= maximum) {
                    return number; /* returns the valid method back to whichever method called it */
                }
                else {
                    System.out.println("Invalid choice. Please enter a number between " + minimum + " and " + maximum);
                }
            }
            //catch error if user does not enter an integer
            catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number");
            }
        }
    }

    //reusable method to validate yes/no answers
    //instead of validating input in each method independently
    public static String getValidatedYesNo() {
        //while loop so user is asked to try again if the answer is not yes or no
        while (true) {
            String userInput = scanner.nextLine().trim(); /* trim used to remove any white space */

            //checks if the user typed in no or yes, not case sensitive
            if (userInput.equalsIgnoreCase("yes") || userInput.equalsIgnoreCase("no")) {
                return userInput; /* returns valid userInput to the method that called it */
            }
            else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'");
            }
        }
    }

    //method to view available movies
    public static void viewAvailableMovies() {
        //checks if there are any movies in the inventory
        if (movieInventory.isEmpty()) {
            System.out.println("There are currently no movies available. Please try again later");
            return; /* exits viewAvailableMovies safely */
        }

        System.out.println("You have selected to view available movies. \nWould you like to continue? (yes/no)"); /* gives user option to go back to menu or continue */
        String choiceToContinue = getValidatedYesNo(); /* validates that the user has entered yes or no using getValidatedYesNo method */

        //only runs if user wants to continue
        if (choiceToContinue.equalsIgnoreCase("yes")) {
            //display available movies
            System.out.println("Here are the available movies:");
            for (int i = 0; i < movieInventory.size(); i++) {
                System.out.println((i + 1) + ". " + movieInventory.get(i).displayMovieInfo()); /* display movie information using the displayMovieInfo method from the Movie class */
            }

            int choice = 0; /* variable to store user's menu choice */
            boolean runningOptions = true; /* boolean variable to control the options loop */
            while (runningOptions) { /* loop to keep the options running until the user chooses to go back to the main menu or exit */
                //gives user the option to book a ticket, go back to the main menu or exit
                System.out.println("\nHere are your options: \n1. Book a ticket \n2. Go back to the main menu \n3. Exit");
                System.out.println("Enter your choice (1-3): ");

                //validation check to ensure the user selects a valid option between 1 and 3 using getValidatedNumber method
                choice = getValidatedNumber(1, 3); /* ensures that user cannot enter zero or negative number or a number above 3, only intger inputs allowed */
                
                runningOptions = false; /* exit loop if user selects a valid option */

                //switch statement to handle the user's menu choice
                switch (choice) {
                    case 1:
                        bookTicket(); /* calls method to book a ticket */
                        break;
                    case 2:
                        cinemaMenu(); /* calls the cinemaMenu method to go back to the main menu */
                        break;
                    case 3:
                        System.out.println("Thank you for using the Cinema Digital Artifact. Goodbye!");
                        runningOptions = false; /* loop ends */
                        break;
                }
            }
        }
        //runs if user doesn't want to continue
        else {
            cinemaMenu(); /* calls the cinemaMenu method to go back to the main menu */
        }
    }

    //method to book a ticket
    public static void bookTicket() {
        System.out.println("You have selected to book a ticket. \nWould you like to continue? (yes/no)"); /* gives user option to go back to menu or continue */
        String choiceToContinue = getValidatedYesNo(); /* validates that the user has entered yes or no using getValidatedYesNo method */

        //only runs if user wants to continue
        if (choiceToContinue.equalsIgnoreCase("yes")) {
            //call helper methods
            String customerName = getCustomerName();
            
            Movie selectedMovie = getMovie();
            //checks if movies are available
            if (selectedMovie == null) {
                return; /* exits bookTicket safely */
            }

            Screening selectedScreening = getScreening(selectedMovie);
            //checks if any screenings are available so null isn't passed into getSeatNumbers
            if (selectedScreening == null) {
                System.out.println("No screenings are available for this movie");
                return; /* exits out of bookTicket safely */
            }

            int numberOfTickets = getNumberOfTickets(selectedScreening); /* asks how many tickets the user wants */

            String[] seatNumbers = getSeatNumbers(selectedScreening, numberOfTickets);

            //add booking to booking inventory
            Booking booking = new Booking(customerName, numberOfTickets, selectedScreening, seatNumbers);

            //display booking information
            System.out.println("Booking successful! Here are your booking details:");
            System.out.println(booking.displayBookingInfo()); /* display booking information using the displayBookingInfo method */

            //confirm user booking and generate a reciept
            String bookingChoice; /* declare variable so it can store text */

            //while loop to keep asking user to enter a valid choice to either confirm or change
            while (true) {
                System.out.println("Please type 'Confirm' in order to confirm your booking");
                System.out.println("If you would like to change any booking details, type 'Change'");

                bookingChoice = scanner.nextLine().trim(); /* read user input, trim to remove white spaces */

                //check whether user has entered either confirm or change, not case sensitive
                if (bookingChoice.equalsIgnoreCase("confirm") || bookingChoice.equalsIgnoreCase("change")) {
                    break; /* exit loop when valid choice is entered */
                }

                System.out.println("Invalid choice. Please enter either 'Confirm' or 'Change"); /* error message if input was invalid */
            }

            //if user wants to confirm
            if (bookingChoice.equalsIgnoreCase("confirm")) {
                //implement payment
                double totalAmount = calcTotal(numberOfTickets); /* total cost of the booking */
                System.out.println("Your total payment is £" + totalAmount);
                PaymentMethod selectedPaymentMethod = getPaymentMethod(); /* allow user to select payment method */
                boolean paymentSuccessful = selectedPaymentMethod.processPayment(totalAmount, scanner); /* process the payment */
                /* calls the same method regardless of users selected payment */
                /* pass the scanner to the selected payment method */

                //check if payment was successful
                if (paymentSuccessful) {
                    //reserve the selected seats now that the customer has confirmed
                    reservedSeats(selectedScreening, seatNumbers); /* pass in the screening that the user chose and the array containing the seats they selected */

                    addBookingToInventory(booking); /* add confirmed booking to inventory */
                    System.out.println(booking.generateReceipt());
                    saveBookingToFile(booking, selectedScreening);
                }
                else {
                    System.out.println("Payment failed. We cannot confirm your booking");
                }
            }
            //if user wants to change
            else if (bookingChoice.equalsIgnoreCase("change")) {
                bookTicket();
            }
            else {
                System.out.println("Please type in a valid choice. Either 'Confirm' or 'Change'");
            }
        }
    }

    //helper methods for booking a ticket
    //users name
    public static String getCustomerName() {
        //while loop to keep asking until the user enters a valid name
        while (true) {
            System.out.println("Please enter your full name: ");
            String customerName = scanner.nextLine().trim(); /* read user input for customer name, trim removes white spaces */
            
            //check that user has entered something, checks whether their are no characters
            if (!customerName.isEmpty()) {
                return customerName; /* return customer name, exits loop when valid name is entered */
            }
            else {
                System.out.println("Invalid input. Your name cannot be empty. Please try again");
            }
        }
    }

    //users movie
    public static Movie getMovie() {
        //checks whether any movies are available
        if (movieInventory.isEmpty()) {
            System.out.println("There are currently no movies available at the moment. Try again later");
            return null; /* exits method safely */
        }

        System.out.println("Here is a reminder of the available movies:");
        for (int i = 0; i < movieInventory.size(); i++) {
            System.out.println((i + 1) + ". " + movieInventory.get(i).displayMovieInfo()); /* display movie information using the displayMovieInfo method from the Movie class */
        }
        
        System.out.println("Please select a movie from the list by entering the corresponding number (1-" + movieInventory.size() + "): ");
        int movieChoice = getValidatedNumber(1, movieInventory.size()); /* get valid movie number between 1 and number of movies using getValidatedNumber method*/
        /* ensures that user cannot enter zero or negative number, only intger inputs allowed */

        return movieInventory.get(movieChoice -1); /* return selected movie object from the movie inventory array list */
    }

    //users number of tickets
    public static int getNumberOfTickets(Screening selectScreening) {
        //number of seats currently available for selected screening
        int availableSeats = selectScreening.getAvailableSeats().length;

        System.out.println("There are currently " + availableSeats + " seat(s) available");
        System.out.println("Please enter the number of tickets you would like to book: ");

        return getValidatedNumber(1, Math.min(10, availableSeats)); /* Math.min will return whichever number is smaller */
    }

    //helper method to calculate total cost of booking
    public static double calcTotal(int numberOfTickets) {
        return numberOfTickets * TICKET_PRICE; /* times the number of tickers by the ticket price */
    }

    //users screening info - date, time and avaliable seats for selected movie
    public static Screening getScreening(Movie selectedMovie) {
        ArrayList<Screening> availableScreenings = new ArrayList<Screening>(); /* array list to store available screenings for the selected movie */

        //find screenings that belong to selected movie
        for (Screening screening : screeningInventory) {
            if (screening.getMovie().equals(selectedMovie)) { /* check if the screening's movie matches the selected movie */
                availableScreenings.add(screening); /* add screening to available screenings array list */
            }
        }

        //check whether any screenings are available for the selected movie
        if (availableScreenings.isEmpty()) {
            System.out.println("Sorry, there are currently no screening available for this movie");
            return null;
        }

        //display available screenings for the selected movie
        System.out.println("Here are the available screenings for the selected movie:");
        for (int i = 0; i < availableScreenings.size(); i++) {
            System.out.println((i + 1) + ". " + availableScreenings.get(i).getScreeningDate() + " at " + availableScreenings.get(i).getScreeningTime() + " - Available Seats: " + String.join(", ", availableScreenings.get(i).getAvailableSeats())); /* display screening date, time and available seats */
        }

        System.out.println("Please select a screening from the list by entering the corresponding number (1-" + availableScreenings.size() + "): ");
        int screeningChoice = getValidatedNumber(1, availableScreenings.size()); /* get valid screening number between 1 and the number of screenings available using getValidatedNumber method*/
        /* ensures that user cannot enter zero or negative number, only intger inputs allowed */

        return availableScreenings.get(screeningChoice -1); /* return selected screening object from the available screenings array list */
    }

    //users seat numbers
    public static String[] getSeatNumbers(Screening selectedScreening, int numberOfTickets) {
        System.out.println("Here are the available seat numbers for the selected movie, date and time:");
        String[] availableSeats = selectedScreening.getAvailableSeats(); /* get available seats for the selected screening */
        System.out.println("                                SCREEN");

        //display available seat numbers for the selected screening using nested for loop
        //nested for loop to display available seat numbers in a grid format
        //use 'X' to indicate booked seats
        for (char row = 'A'; row <= 'F'; row++) { /* outer loop for rows */
            System.out.print(row + " "); /* print row letter */
            for (int seat = 1; seat <= 15; seat++) { /* inner loop for seats */
                String seatName = row + "" + seat; /* create seat name, empty string needed to java treats this as a string */
                boolean isAvailable = false; /* boolean variable to check if seat is available */
                for (String availableSeat : availableSeats) { /* loop through available seats */
                    if (availableSeat.equals(seatName)) { /* check if seat is available */
                        isAvailable = true; /* set isAvailable to true if seat is available */
                        break; /* exit loop if seat is available */
                    }
                }
                if (isAvailable) { /* check if seat is available */
                    System.out.print("[" + seatName + "] "); /* print available seat name */
                }
                else {
                    System.out.print("[X] "); /* print 'X' if seat is booked */
                }
            }
            System.out.println(); /* print new line after each row */
        }
        //array to store selected seat numbers
        String[] selectedSeatNumbers = new String[numberOfTickets];

        //loop to get user input for seat numbers
        for (int i = 0; i < numberOfTickets; i++) {
            System.out.println("Please enter the seat number for ticket " + (i + 1) + ":");
            String seatChoice = scanner.nextLine().trim().toUpperCase(); /* read user input for seat choice and convert to uppercase and remove white space */

            boolean isAvailable = false; /* boolean variable to check if seat is available */
            //loop through available seats to check if seat is available
            for (String availableSeat : availableSeats) {
                if (availableSeat.equalsIgnoreCase(seatChoice)){ /* ignore upper and lower case differences */
                    isAvailable = true; /* set isAvailable to true if seat is available */
                    break; /* exit loop if seat is available */
                }
            }

            //for loop to check all previous selections
            //to check if user has already selected this seat
            for (int j = 0; j < i; j++) { /* 'i' represents the current ticket being selected, j represents the previous seats user has selected */
                //compare new seat choice with previously selected seat
                if (selectedSeatNumbers[j].equalsIgnoreCase(seatChoice)) {
                    isAvailable = false; /* seat no longer available */
                    System.out.println("You have already selected this seat. Please choose another seat option from the layout above");
                    break; /* exit loop */
                }
            }

            //check whether chosen seat is available or not
            if (isAvailable) {
                selectedSeatNumbers[i] = seatChoice; /* add seat to array */
            }
            //tell the user the seat isn't available
            if (!isAvailable){
                System.out.println("Unfortunately this seat is unavaible. Please select another seat");
                i--; /* so that the customer is able to select that tickets seat again */
            }
        }
        //return array containing all the seats customer has selected
        return selectedSeatNumbers;
    }

    //helper method to reserve seats selected by the user after booking confirmation
    //method is needed so that customers seats are not removed if they do not confirm their booking
    public static void reservedSeats(Screening selectedScreening, String[] seatNumbers) {
        ArrayList<String> remainingSeats = new ArrayList<String>(); /* array list to store remaining available seats */

        String[] availableSeats = selectedScreening.getAvailableSeats(); /* get current available seats for selected screening */

        //for loop to loop through all current available seats
        for (String seat : availableSeats) {
            boolean isSelected = false; /* checks if this seat has been selected */

            //compares if available seat with users selected seat
            for (String selectedSeat : seatNumbers) {
                if (seat.equalsIgnoreCase(selectedSeat)) {
                    isSelected = true;
                    break; /* stop checking when match is found */
                }
            }

            //only keeps seats that user didn't select
            if (!isSelected) {
                remainingSeats.add(seat);
            }
        }
        //convert arraylist back into an array and update screening object and create a new string with inital length of 0
        selectedScreening.setAvailableSeats(remainingSeats.toArray(new String[0]));
    }

    //method to allow user to select payment method
    public static PaymentMethod getPaymentMethod() {
        //while loop to keep asking until user selects valid payment method
        while (true) {
            System.out.println("Select your payment method (1 or 2):");
            System.out.println("1. Card");
            System.out.println("2. Cash");
            String choice = scanner.nextLine().trim();

            //return correct payment object
            switch (choice) { /* switch to handle users choice */
                case "1":
                    return new CardPayment();
                case "2":
                    return new CashPayment();
                default:
                    System.out.println("Invalid choice. Please select 1 or 2");
            }
        }
    }

    //helper method to check if a booking id already exists in the booking inventory
    public static boolean bookingIDExists(String bookingID) {
        //for loop to loop through all existing bookings
        for (Booking booking : bookingInventory) {
            //compare new Booking ID with the existing Booking ID
            if (booking.getBookingID().equals(bookingID)) {
                return true; /* Booking ID already exists */
            }
        }
        return false; /* Booking ID doesn't already exists */
    }

    //method to add a confirmed booking to inventory - implemented so JUnit testing can be done on bookingIDExists
    public static void addBookingToInventory(Booking booking) {
        //gives program a controlled way to add bookings without exposing inventory list, as it is private
        //prevents null booking from being added
        //allows JUnit test to create a booking and add it directly without running the entire interactive booking process
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }

        bookingInventory.add(booking);
    }

    //helper method to save booking to bookings.csv
    public static void saveBookingToFile(Booking booking, Screening screening) {
        //normal bookings.csv file for cinema workflow
        String filePath = "C:\\Users\\flora\\OneDrive - MMU\\Digital & Technology Solutions Degree Apprenticeship\\Lab\\6G4Z0044 - Introduction to Programming\\Digital Artifact - Assignment\\bookings.csv";

        //call overload method to save booking
        saveBookingToFile(booking, screening, filePath);
    }

    //helper method to read the bookings in the bookings.csv
    //declare method as an array so it can store any possible matching bookings
    //use a boolean to get exact comparison if customer is searching by booking ID
    public static ArrayList<String> readBookingFromFile(String bookingInfo, boolean searchBookingID) {
        //normal bookings.csv file for cinema workflow
        String filePath = "C:\\Users\\flora\\OneDrive - MMU\\Digital & Technology Solutions Degree Apprenticeship\\Lab\\6G4Z0044 - Introduction to Programming\\Digital Artifact - Assignment\\bookings.csv";
        /* tells java which file to read to */

        //call the overloaded method to read csv
        return readBookingFromFile(bookingInfo, searchBookingID, filePath);
    }

    //method to cancel a booking
    public static void cancelBooking() {
        //normal bookings.csv file for cinema workflow
        String filePath = "C:\\Users\\flora\\OneDrive - MMU\\Digital & Technology Solutions Degree Apprenticeship\\Lab\\6G4Z0044 - Introduction to Programming\\Digital Artifact - Assignment\\bookings.csv";

        //call overload method to cancel booking
        cancelBooking(filePath);
    }

    //helper method to delete a booking from bookings.csv
    public static boolean deleteBookingFromFile(String bookingID) {
        String filePath = "C:\\Users\\flora\\OneDrive - MMU\\Digital & Technology Solutions Degree Apprenticeship\\Lab\\6G4Z0044 - Introduction to Programming\\Digital Artifact - Assignment\\bookings.csv";
        /* tells java which file to read to */

        //call the overload method
        return deleteBookingFromFile(bookingID, filePath);
    }

    //helper method to restore seats when a booking is cancelled
    public static void restoreSeats(String selectedBooking) {
        String[] bookingInfo = selectedBooking.split(","); /* split the booking info from bookings.csv into its fields */

        //retrieve movie title, screening date and screening time
        String movieTitle = bookingInfo[2];
        String screeningDate = bookingInfo[4];
        String screeningTime = bookingInfo[5];

        //retrieve all seats that were booked
        String[] cancelledSeats = bookingInfo[6].split("\\s*\\|\\s*"); /* allows spaces either side of '|' separator */

        //for loop to find the screening that belongs to the booking
        for (Screening screening : screeningInventory) {
            if (screening.getMovie().getTitle().equalsIgnoreCase(movieTitle) && screening.getScreeningDate().equals(screeningDate) && screening.getScreeningTime().equals(screeningTime)) {
                ArrayList<String> availableSeats = new ArrayList<>(Arrays.asList(screening.getAvailableSeats()));

                //for loop to add the cancelled seats back into available seats
                for (String seat : cancelledSeats) {
                    //stop a seat from being added twice
                    if(!availableSeats.contains(seat.trim())) {
                        availableSeats.add(seat.trim());
                    }
                }

                //update the screening with the restored seats
                screening.setAvailableSeats(availableSeats.toArray(new String[0])); /* toArray converts the array list into an array as screening stores seats as a String[] */
                /* String[0] teels java a string array is wanted */
                break; /* exit loop once the correct screening has been found */
            }
        }
    }

    //return copy of inventories so it can be accessed by the CinemaDigitalArtifactTest file - JUnit test, without it being able to modify original list
    //original inventories are private so JUnit test file will not be able to access
    //copy of movie inventory
    public static ArrayList<Movie> getMovieInventory() {
        return new ArrayList<Movie>(movieInventory);
    }

    //copy of booking inventory
    public static ArrayList<Booking> getBookingInventory() {
        return new ArrayList<Booking>(bookingInventory);
    }

    //copy of screening inventory
    public static ArrayList<Screening> getScreeningInventory() {
        return new ArrayList<Screening>(screeningInventory);
    }

    //second bookings.csv file to be used for JUnit testing
    public static void saveBookingToFile(Booking booking, Screening screening, String filePath) {
        try (FileWriter myBookings = new FileWriter(filePath, true)) {
            /* try-with resource, so file automatically closes. Added 'true', to append the file so a new booking can be added without overwritting the file */
            //append booking details
            myBookings.write(System.lineSeparator()
                + booking.getBookingID() + ","
                + booking.getCustomerName() + ","
                + screening.getMovie().getTitle() + ","
                + booking.getNumberOfTickets() + ","
                + screening.getScreeningDate() + ","
                + screening.getScreeningTime() + ","
                + String.join(" |", booking.getSeatNumbers()));
            /* use System.lineSeparator instead of \n as it makes file handling more portable between Windows, macOS and Linux*/
            /* called methods to add all relevant information to csv file */
            /* used String.toJoin to separate multiple seat numbers */
            System.out.println("Booking added to the system successfully");
        }
        catch (IOException e) {
            System.out.println("Error occurred. Booking has not been added to the system");
            e.printStackTrace();
        }
    }

    //overloaded method of readBookingFromFile so JUnit test can read it
    public static ArrayList<String> readBookingFromFile(String bookingInfo, boolean searchBookingID, String filePath) {
        ArrayList<String> matchingBookings = new ArrayList<>();
        File myBookings = new File(filePath);

        try (Scanner bookingsReader = new Scanner(myBookings)) {
            //if loop to skip the headings in the csv file
            if (bookingsReader.hasNextLine()) {
                bookingsReader.nextLine();
            }

            //while loop to run while there is a booking in the file
            while (bookingsReader.hasNextLine()) {
                String bookingDetails = bookingsReader.nextLine();

                //if statement to check if customer is searching by booking ID
                if (searchBookingID) {
                    String [] arrayBookingDetails = bookingDetails.split(","); /* split() to separate csv into individual fields */

                    if (arrayBookingDetails[0].equals(bookingInfo)) { /* [0] used as booking ID is the first row */
                        matchingBookings.add(bookingDetails);
                    }
                }
                //search using other booking information
                else {
                    if (bookingDetails.toLowerCase().contains(bookingInfo.toLowerCase())) {
                        matchingBookings.add(bookingDetails);
                    }
                }
            }
        }
        catch (IOException e) {
            System.out.println("Error occurred. Unable to access bookings");
        }

        return matchingBookings; /* return matching bookings */
    }

    //overloaded method of deleteBookingFromFile so JUnit test can read it
    public static boolean deleteBookingFromFile(String bookingID, String filePath) {
        ArrayList<String> remainingBookings = new ArrayList<>(); /* empty array list to store bookings that should remain in the bookings.csv file */
        File myBookings = new File(filePath);

        boolean bookingFound = false; /* to check if the booking we want to delete is in the file */

        //read all bookings from the bookings.csv file
        try (Scanner bookingsReader = new Scanner(myBookings)) { /* try-with resource */
            //read through bookings.csv one line at a time
            while (bookingsReader.hasNextLine()) {
                String bookingDetails = bookingsReader.nextLine(); /* store next line in bookings.csv as a string */

                //keep the header row when rewriting file
                if (bookingDetails.startsWith("BookingID")) {
                    remainingBookings.add(bookingDetails); /* add heading to arraylist */
                }
                //if line isn't heading then it is booking info
                else {
                    String currentID = bookingDetails.split(",")[0].trim(); /* split used to separate fields, first field index is booking ID, trim to remove any white space */

                    //keep the booking if the Booking ID doesn't match
                    if (!currentID.equals(bookingID)) {
                        remainingBookings.add(bookingDetails); /* add to array list */
                    }
                    //if booking ID matches
                    else {
                        bookingFound = true; /* booking was found, don't add to array list */
                    }
                }
            }
        }
        //catch errors
        catch (IOException e) {
            System.out.println("Error occurred. Unable to access bookings");
            return false; /* booking couldn't be deleted */
        }

        // only rewrite to file if booking was found
        if (bookingFound) {
            try (FileWriter bookingsWriter = new FileWriter(myBookings)) { /* FileWriter overwrites to exsisting file, so true not needed */
                //loop through all bookings we want to keep
                for (String booking : remainingBookings) {
                    bookingsWriter.write(booking + System.lineSeparator()); /* write remaining bookings in booking.csv, System.lineSeparator() adds a new line after each booking */
                }

                return true; /* booking was found and file was rewritten */
            }
            //catch errors
            catch (IOException e) {
                System.out.println("Error ocurred. Unable to update bookings");
                return false; /* bookings.csv was not updated */
            }
        }
        return false; /* booking ID was not found in bookings.csv */
    }

    public static void cancelBooking(String filePath) {
        System.out.println("You have selected to cancel a booking. \nWould you like to continue? (yes/no)"); /* gives user option to go back to menu or continue */
        String choiceToContinue = getValidatedYesNo(); /* validates that the user has entered yes or no using getValidatedYesNo method */

        //only runs if user wants to continue
        if (choiceToContinue.equalsIgnoreCase("yes")) {
            System.out.println("Do you know your booking ID?");
            choiceToContinue = getValidatedYesNo(); /* validates that the user has entered yes or no using getValidatedYesNo method */

            ArrayList<String> matchingBookings; /* declare matching bookings array list */

            //if user knows the booking ID, search using the booking ID
            if (choiceToContinue.equalsIgnoreCase("yes")) {
                System.out.println("Please enter you booking ID below:");

                String bookingInfo; /* declare variable so it can store text*/

                //while loop to keep asking until user enters something
                while (true) {
                    bookingInfo = scanner.nextLine().trim(); /* user input for bookingID, trim to remove white space */

                    //check that booking ID is not empty
                    if (!bookingInfo.isEmpty()) {
                        break; /* exit loop when valid input is entered */
                    }
                    System.out.println("Booking ID cannot be empty. Please enter valid choice");
                }
                matchingBookings = readBookingFromFile(bookingInfo, true, filePath); /* call the read method, true indicates the exact booking ID search */
            }
            //if user doesn't know the booking ID, search using other info
            else {
                System.out.println("Please provide any relevant informtion from your booking.\ne.g. Full Name, Movie Title, Number of Tickets, Booking Date, Booking Time, Seat Number(s)");

                String bookingInfo; /* declare variable so it can store text*/

                //while loop to keep asking until user enters info
                while (true) {
                    bookingInfo = scanner.nextLine().trim(); /* user input for bookingID, trim to remove white space */

                    //check that users given info is not empty
                    if (!bookingInfo.isEmpty()) {
                        break; /* exit loop when valid input in entered */
                    }
                    System.out.println("Relevant information cannot be empty. Please enter valid choice");
                }
                matchingBookings = readBookingFromFile(bookingInfo, false, filePath); /* call read method, false indicates a general search */
            }

            //check if any bookings were found
            if (matchingBookings.isEmpty()) {
                System.out.println("No matching bookings were found");
            }
            //if at least one booking was found
            else {
                String selectedBooking = ""; /* variable to store booking that user wants to cancel */

                //if more than one booking is found
                if (matchingBookings.size() > 1) {
                    System.out.println("More than one booking was found:");

                    //for loop to loop through array list and display each booking
                    for (String booking : matchingBookings) {
                        System.out.println(booking.replace("," , ", ")); /* use replace() method for space after each comma */
                    }

                    //use boolean variable and ask customer to identify correct booking
                    boolean validBookingID = false;

                    //keep asking for bookingID until it matches a dislayed booking
                    while (!validBookingID) {
                        System.out.println("Please select the Booking ID of the booking you wish to cancel");
                        String selectedID = scanner.nextLine().trim();

                        //for loop to loop through all matching booking to check users booking ID
                        for (String booking : matchingBookings) {
                            String bookingID = booking.split(",")[0].trim(); /* split used to separate fields, first field index is booking ID, trim to remove any white space */

                            //compare user booking ID with booking ID from bookings.csv file
                            if (bookingID.equals(selectedID)) {
                                selectedBooking = booking; /* store booking info if booking IDs match */
                                validBookingID = true; /* change to true as valid booking ID entered */
                                break; /* stop checking bookings */
                            }
                        }

                        //if no valid match found, repeat loop
                        if (!validBookingID) {
                            System.out.println("This Booking ID doesn't match any of the bookings displayed. Enter the correct Booking ID");
                        }
                    }
                }
                //if only one booking is found
                else {
                    selectedBooking = matchingBookings.get(0);
                    System.out.println("Booking found");
                    System.out.println(selectedBooking.replace("," , ", ")); /* display bookings */
                }

                //confirm the correct booking
                System.out.println("Is this the correct booking?");
                choiceToContinue = getValidatedYesNo(); /* validates that the user has entered yes or no using getValidatedYesNo method */

                //if is it the correct booking
                if (choiceToContinue.equalsIgnoreCase("yes")) {
                    System.out.println("Are you sure you want to cancel your booking? (yes/no)"); /* final cancellation confirmation */
                    choiceToContinue = getValidatedYesNo(); /* validates that the user has entered yes or no using getValidatedYesNo method */

                    //if user wants to cancel
                    if (choiceToContinue.equalsIgnoreCase("yes")) {
                        String bookingID = selectedBooking.split(",")[0].trim(); /* split used to separate fields, first field index is booking ID, trim to remove any white space */

                        if (deleteBookingFromFile(bookingID, filePath)) { /* call delete method to check booking was removed */
                            restoreSeats(selectedBooking); /* restore seats from the cancelled booking */
                            bookingInventory.removeIf(booking -> booking.getBookingID().equals(bookingID)); /* removes booking from booking inventory */
                            /* removeIf check each booking object in the inventory, compares the booking ID with the booking ID being cancelled and removed the matching booking from the list */
                            System.out.println("Your booking has been successfully cancelled");
                        }
                        else {
                            System.out.println("Unable to cancel booking. Please try again");
                        }
                    }
                    //if user doesn't want to cancel
                    else {
                        System.out.println("Aborting cancellation...\nYour booking has not been cancelled");
                    }
                }
                //if it was not correct booking
                else {
                    System.out.println("Your booking was never confirmed");
                }
            }
        }
    }
}
