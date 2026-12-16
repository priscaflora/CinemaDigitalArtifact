//implements PaymentMethod interface
public class CashPayment implements PaymentMethod {
    //method to process cash payment
    @Override /* implementing method delcared in PaymentMethod */
    public boolean processPayment(double amount) {
        System.out.println("Processing cash payment of £" + amount); /* amount being paid */
        System.out.println("Cash payment successful!");
        return true; /* payment succeeded */
    }
}
