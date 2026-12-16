//import packages
package cinema.payment;

import java.util.Scanner;

//implements PaymentMethod interface
public class CashPayment implements PaymentMethod {
    //method to process cash payment
    @Override /* implementing method delcared in PaymentMethod */
    public boolean processPayment(double amount, Scanner scanner) { /* uses original scanner in CinemaDigitalArtifact so another scanner doesn't need to be created */
        System.out.println("Cash payment amount: £" + amount); /* amount to pay */

        //while loop to keep asking user for a valid choice
        while (true) {
            System.out.println("Has your cash payment been successful? (yes/no)");
            String paymentConfirmation = scanner.nextLine().trim();

            //if payment successful
                if (paymentConfirmation.equalsIgnoreCase("yes")) {
                System.out.println("Cash payment successful!");
                return true; /* payment succeeded */
            }
            //if payment unsuccessful
            else if (paymentConfirmation.equalsIgnoreCase("no")) {
            System.out.println("Cash payment failed");
            return false;
            }
            else {
                System.out.println("Invalid input. Please enter yes or no");
            }
        }
    }
}
