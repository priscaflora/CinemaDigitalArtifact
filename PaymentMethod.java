public interface PaymentMethod { /* interface to define what behaviour is required by all payment methods */
    //method that each payment class must implement
    boolean processPayment(double amount); /* returns true if payment is successful */
}
