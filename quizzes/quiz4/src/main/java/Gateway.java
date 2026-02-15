public abstract class Gateway {
    private double paymentAmount;

    public Gateway(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public double getPaymentAmount() {
        return this.paymentAmount;
    }

}
