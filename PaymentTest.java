//import packages
package test; /* test package */

import cinema.payment.CardPayment; /* import CardPayment */
import cinema.payment.CashPayment; /* import CashPayment */
import java.util.Scanner; /* import scanner */

//JUnit assertion methods
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class PaymentTest {
    //TC-PAY-001: Verify successful card payment
    @Test
    public void testSuccessfulCardPayment() {
        Scanner scanner = new Scanner("yes"); /* simulate user entering 'yes' into scanner */

        CardPayment cardPayment = new CardPayment(); /* create a CardPayment object */
        boolean result = cardPayment.processPayment(10.00, scanner); /* process payment with amount 10.00 */
        assertTrue(result, "Successful card payment"); /* check that payment method returns true */

        scanner.close(); /* close scanner */
    }

    //TC-PAY-002: Verify unsuccessful card payment
    @Test
    public void testUnsuccessfulCardPayment () {
        Scanner scanner = new Scanner("no"); /* simulate user entering 'no' into scanner */

        CardPayment cardPayment = new CardPayment(); /* create a CardPayment object */
        boolean result = cardPayment.processPayment(10.00, scanner); /* process payment with amount 10.00 */
        assertFalse(result, "Unsuccessful card payment"); /* check that payment method returns false */

        scanner.close(); /* close scanner */
    }

    //TC-PAY-003: Verify invalid card payment confirmation
    @Test
    public void testInvalidCardPaymentConfirmation() {
        Scanner scanner = new Scanner("maybe\nyes"); /* simulate user entering an invalid response followed by a valid 'yes' into scanner */

        CardPayment cardPayment = new CardPayment(); /* create a CardPayment object */
        boolean result = cardPayment.processPayment(10.00, scanner); /* process payment with amount 10.00 */
        assertTrue(result, "Successful card payment"); /* check that payment method continues after invalid input and returns true after receiving 'yes' */

        scanner.close(); /* close scanner */
    }

    //TC-PAY-004: Verify payment confirmation input formatting
    @Test
    public void testCardPaymentConfirmationInputFormat() {
        //Test 1
        Scanner yesScanner = new Scanner("  YES   "); /* simulate user entering 'YES' into scanner with surrounding spaces*/

        CardPayment cardPayment = new CardPayment(); /* create a CardPayment object */
        boolean yesResult = cardPayment.processPayment(10.00, yesScanner); /* process payment with amount 10.00 */
        assertTrue(yesResult, "Successful card payment"); /* check that payment method returns true */

        yesScanner.close(); /* close scanner */

        //Test 2
        Scanner noScanner = new Scanner("   no   "); /* simulate user entering 'no' into scanner with surrounding spaces*/

        boolean noResult = cardPayment.processPayment(10.00, noScanner); /* process payment with amount 10.00 */
        assertFalse(noResult, "Unsuccessful card payment"); /* check that payment method returns false */

        noScanner.close(); /* close scanner */
    }

    //TC-PAY-005: Verify successful cash payment
    @Test
    public void testSuccessfulCashPayment() {
        Scanner scanner = new Scanner("yes"); /* simulate user entering 'yes' into scanner */

        CashPayment cashPayment = new CashPayment(); /* create a CashPayment object */
        boolean result = cashPayment.processPayment(10.00, scanner); /* process payment with amount 10.00 */
        assertTrue(result, "Successful cash payment"); /* check that payment method returns true */

        scanner.close(); /* close scanner */
    }

    //TC-PAY-006: Verify unsuccessful cash payment
    @Test
    public void testUnsuccessfulCashPayment () {
        Scanner scanner = new Scanner("no"); /* simulate user entering 'no' into scanner */

        CashPayment cashPayment = new CashPayment(); /* create a CashPayment object */
        boolean result = cashPayment.processPayment(10.00, scanner); /* process payment with amount 10.00 */
        assertFalse(result, "Unsuccessful cash payment"); /* check that payment method returns false */

        scanner.close(); /* close scanner */
    }

    //TC-PAY-007: Verify invalid cash payment confirmation
    @Test
    public void testInvalidCashPaymentConfirmation() {
        Scanner scanner = new Scanner("maybe\nyes"); /* simulate user entering an invalid response followed by a valid 'yes' into scanner */

        CashPayment cashPayment = new CashPayment(); /* create a CashPayment object */
        boolean result = cashPayment.processPayment(10.00, scanner); /* process payment with amount 10.00 */
        assertTrue(result, "Successful cash payment"); /* check that payment method continues after invalid input and returns true after receiving 'yes' */

        scanner.close(); /* close scanner */
    }

    //TC-PAY-008: Verify payment confirmation input formatting
    @Test
    public void testCashPaymentConfirmationInputFormat() {
        //Test 1
        Scanner yesScanner = new Scanner("  YES   "); /* simulate user entering 'YES' into scanner with surrounding spaces*/

        CashPayment cashPayment = new CashPayment(); /* create a CashPayment object */
        boolean yesResult = cashPayment.processPayment(10.00, yesScanner); /* process payment with amount 10.00 */
        assertTrue(yesResult, "Successful cash payment"); /* check that payment method returns true */

        yesScanner.close(); /* close scanner */

        //Test 2
        Scanner noScanner = new Scanner("   no   "); /* simulate user entering 'no' into scanner with surrounding spaces*/

        boolean noResult = cashPayment.processPayment(10.00, noScanner); /* process payment with amount 10.00 */
        assertFalse(noResult, "Unsuccessful cash payment"); /* check that payment method returns false */

        noScanner.close(); /* close scanner */
    }
}
