public class Square extends Gateway {

    private final int locationId;

    public Square(double paymentAmount, int locationId) {
        super(paymentAmount);
        this.locationId = locationId;
    }

    public int getLocationId() {
        return this.locationId;
    }

    public void makeTransaction() {
        String processString = "=== SQUARE TRANSACTION ===" + '\n' +
                "AMOUNT: " + this.getPaymentAmount() + '\n' +
                "LOCATION ID: " + this.getLocationId() + '\n';
        System.out.println(processString);
    }

}
