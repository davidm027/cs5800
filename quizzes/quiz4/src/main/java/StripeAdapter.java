public class StripeAdapter implements GatewayAdapter {

    private Stripe stripeSystem;

    public StripeAdapter(Stripe stripeSystem) {
        this.stripeSystem = stripeSystem;
    }

    @Override
    public void process() {
        this.stripeSystem.makePayment();
    }

}
