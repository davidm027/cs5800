public class Stripe extends Gateway {

    private final String cardholderName;
    private final String cardNumber;
    private final String cardExpirationDate;

    public Stripe(double paymentAmount, String cardholderName, String cardNumber, String cardExpirationDate) {
        super(paymentAmount);
        this.cardholderName = cardholderName;
        this.cardNumber = cardNumber;
        this.cardExpirationDate = cardExpirationDate;
    }

    public String getCardholderName() {
        return this.cardholderName;
    }

    public String getCardNumber() {
        return this.cardNumber;
    }

    public String getCardExpirationDate() {
        return this.cardExpirationDate;
    }

    public void makePayment() {
        String processString = "--- STRIPE PAYMENT ---" + '\n' +
                "AMOUNT: " + this.getPaymentAmount() + '\n' +
                "BY: " + this.getCardholderName() + '\n' +
                "USING CARD: " + this.getCardNumber() +
                ", expires " + this.getCardExpirationDate() + '\n';
        System.out.println(processString);
    }
}
