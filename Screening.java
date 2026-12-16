//import packages
package cinema;

import java.util.Arrays; /* import array */

public class Screening {
    //variables
    private Movie movie;
    private String screeningDate;
    private String screeningTime;
    private String[] availableSeats; /* stores available seats */
    
    //constructor
    public Screening(Movie movie, String screeningDate, String screeningTime, String[] availableSeats) {
        this.movie = movie;
        this.screeningDate = screeningDate;
        this.screeningTime = screeningTime;
        this.availableSeats = Arrays.copyOf(availableSeats, availableSeats.length); /* creates a copy of available seats array to prevent data modification */
    }

    //getters and setters
    //movie
    public void setMovie(Movie movie) {
        this.movie = movie;
    }
    public Movie getMovie() {
        return this.movie;
    }

    //screening date
    public void setScreeningDate(String screeningDate) {
        this.screeningDate = screeningDate;
    }
    public String getScreeningDate() {
        return this.screeningDate;
    }

    //screening time
    public void setScreeningTime(String screeningTime) {
        this.screeningTime = screeningTime;
    }
    public String getScreeningTime() {
        return this.screeningTime;
    }

    //available seats
    //stores a copy of array to protect orginal data
    public void setAvailableSeats(String[] availableSeats) {
        this.availableSeats = Arrays.copyOf(availableSeats, availableSeats.length);
        /* .length to tell java how many elements the array contains */
    }
    //returns a copy of the available seats array to protect original data
    public String[] getAvailableSeats() {
        return Arrays.copyOf(this.availableSeats, this.availableSeats.length);
        /* Arrays.copyOf, creates a new array containing the same seat values */
        /* any changes made to the returned array won't directly affect the screening objects internal array */
        /* .length to tell java how many elements the array contains */
    }
}
