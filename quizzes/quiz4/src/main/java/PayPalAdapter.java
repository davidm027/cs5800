public class PayPalAdapter implements GatewayAdapter {

    private PayPal paypalSystem;

    public PayPalAdapter(PayPal paypalSystem) {
        this.paypalSystem = paypalSystem;
    }

    @Override
    public void process() {
        this.paypalSystem.process();
    }

}
