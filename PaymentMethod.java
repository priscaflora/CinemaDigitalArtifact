//import packages
package cinema.payment;

import java.util.Scanner;

public interface PaymentMethod { /* interface to define what behaviour is required by all payment methods */
    //method that each payment class must implement
    boolean processPayment(double amount, Scanner scanner); /* returns true if payment is successful */
    /* uses original scanner in CinemaDigitalArtifact so another scanner doesn't need to be created */
}
