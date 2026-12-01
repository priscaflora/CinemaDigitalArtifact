//import packages
import java.util.Scanner; /* import scanner to read user input */
import java.util.ArrayList; /* import array list to store movie objects */

public class CinemaDigitalArtifact {
    //create object scanner to be read by all methods in the class
    static Scanner scanner = new Scanner(System.in); /* scanner must be static to be accessed by all methods */

    //array lists
    static ArrayList<Movie> movieInventory = new ArrayList<Movie>(); /* array list must be static to be accessed by all methods */
    static ArrayList<Booking> bookingInventory = new ArrayList<Booking>(); /* array list must be static to be accessed by all methods */

    //main method to run the cinema digital artifact program
    public static void main(String[] args) {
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

        //call the cinemaMenu method to display the menu and handle user input
        cinemaMenu();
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

            choice = scanner.nextInt(); /* read user input for menu choice */
            scanner.nextLine(); /* clear the input buffer */

            //validation check to ensure the user selects a valid option between 1 and 4
            if (choice < 1 || choice > 4) {
                System.out.println(choice + " is an invalid choice. Please select a valid option (1-4).");
                continue; /* sends program back to the top of the loop */
            }
            else{
                runningMenu = false; /* loop ends if user selects a valid option */
            }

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

    //method to view available movies
    public static void viewAvailableMovies() {
        System.out.println("You have selected to view available movies. \nWould you like to continue? (yes/no)"); /* gives user option to go back to menu or continue */
        String choiceToContinue = scanner.nextLine(); /* read user input for choice to continue */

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
                choice = scanner.nextInt(); /* read user input for menu choice */
                scanner.nextLine(); /* clear the input buffer */

                //validation check to ensure the user selects a valid option between 1 and 3
                if (choice < 1 || choice > 3) {
                    System.out.println(choice + " is an invalid choice. Please select a valid option (1-3).");
                    continue; /* sends program back to the top of the loop */
                }
                else{
                    runningOptions = false; /* loop ends if user selects a valid option */
                }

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
        String choiceToContinue = scanner.nextLine(); /* read user input for choice to continue */

        //only runs if user wants to continue
        if (choiceToContinue.equalsIgnoreCase("yes")) {
            //call helper methods
            String customerName = getCustomerName();
            Movie selectedMovie = getMovie();
            int numberOfTickets = getNumberOfTickets();
            String bookingDate = getBookingDate();
            String bookingTime = getBookingTime();
            String[] seatNumbers = getSeatNumbers();

            //add booking to booking inventory
            Booking booking = new Booking(customerName, selectedMovie, numberOfTickets, bookingDate, bookingTime, seatNumbers);
            bookingInventory.add(booking);

            //display booking information
            System.out.println("Booking successful! Here are your booking details:");
            System.out.println(booking.displayBookingInfo()); /* display booking information using the displayBookingInfo method */
        }
    }

    //helper methods for booking a ticket
    //users name
    public static String getCustomerName() {
        System.out.println("Please enter your full name: ");
        String customerName = scanner.nextLine(); /* read user input for customer name */
        return customerName; /* return customer name */
    }

    //users movie
    public static Movie getMovie() {
        System.out.println("Please select a movie from the list by entering the corresponding number");
        System.out.println("Or type '0' to view avaiable movies: ");
        int movieChoice = scanner.nextInt(); /* read user input for movie choice */

        if (movieChoice == 0) {
            System.out.println("Here are the available movies:");
            for (int i = 0; i < movieInventory.size(); i++) {
                System.out.println((i + 1) + ". " + movieInventory.get(i).displayMovieInfo()); /* display movie information using the displayMovieInfo method from the Movie class */
            }
        }
        return movieInventory.get(movieChoice - 1); /* return movie object from array list */
    }

    //users number of tickets
    public static int getNumberOfTickets() {
        System.out.println("Please enter the number of tickets you would like to book: ");
        int numberOfTickets = scanner.nextInt(); /* read user input for number of tickets */
        scanner.nextLine(); /* clear the input buffer */
        return numberOfTickets; /* return number of tickets */
    }

    //users booking date
    public static String getBookingDate() {
        System.out.println("Please enter the date you would like to book the tickets for (dd/mm/yyyy): ");
        String bookingDate = scanner.nextLine(); /* read user input for booking date */
        return bookingDate; /* return booking date */
    }

    //users booking time
    public static String getBookingTime() {
        System.out.println("Here are the avaiable movie times for the selected movie:");
        //find a way to have specific movie times according to the movie, seat and date
        //movie time should be affected by users previous choices
        String bookingTime = scanner.nextLine(); /* read user input for booking time */
        return bookingTime; /* return booking time */
    }

    //users seat numbers
    public static String[] getSeatNumbers() {
        System.out.println("Here are the available seat numbers for the selected movie and time:");
        //find a way to have specific seat numbers according to the movie, seat and date
        //seat numbers should be affected by users previous choices
        //display in a box format
        return new String[0]; // Placeholder - replace with actual seat numbers
    }

    //method to cancel a booking
    public static void cancelBooking() {
        System.out.println("You have selected to cancel a booking. \nWould you like to continue? (yes/no)"); /* gives user option to go back to menu or continue */
    }
}
