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
        this.availableSeats = availableSeats;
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
    public void setAvailableSeats(String[] availableSeats) {
        this.availableSeats = availableSeats;
    }
    public String[] getAvailableSeats() {
        return this.availableSeats;
    }
}
