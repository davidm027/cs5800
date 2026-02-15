public class GenericAdapter {

    private Gateway gateway;
    private GatewayAdapter gatewayAdapter;

    public GenericAdapter(Gateway gateway) {
        switch (gateway) {
            case PayPal payPal -> this.gatewayAdapter = new PayPalAdapter(payPal);
            case Stripe stripe -> this.gatewayAdapter = new StripeAdapter(stripe);
            case Square square -> this.gatewayAdapter = new SquareAdapter(square);
            case null, default -> throw new IllegalArgumentException("Unknown Gateway");
        }
    }

    public void process() {
        this.gatewayAdapter.process();
    }

}
