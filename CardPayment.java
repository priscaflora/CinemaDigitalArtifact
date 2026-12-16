//implements PaymentMethod interface
public class CardPayment implements PaymentMethod {
    //method to process a card payment
    @Override /* implementing method delcared in PaymentMethod */
    public boolean processPayment(double amount) {
        System.out.println("Processing card payment of £" + amount); /* amount being paid */
        System.out.println("Card payment successful!");
        return true; /* payment succeeded */
    }
}
