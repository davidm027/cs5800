public class PayPal extends Gateway {

    private final String emailAddress;

    public PayPal(double paymentAmount, String emailAddress) {
        super(paymentAmount);
        this.emailAddress = emailAddress;
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    public void process() {
        String processString = "+++ PAYPAL TRANSACTION +++" + '\n' +
                "AMOUNT: " + this.getPaymentAmount() + '\n' +
                "BY: " + this.getEmailAddress() + '\n';
        System.out.println(processString);
    }

}
