public class Driver {
    public static void main(String[] args) {


        System.out.println("using specific gateway adapters");
        PayPalAdapter payPalAdapter = new PayPalAdapter(new PayPal(22.99, "person@example.com"));
        StripeAdapter stripeAdapter = new StripeAdapter(new Stripe(42.99, "Alice Roberts", "1234" +
                "-5678-9012-3456", "01/2031"));
        SquareAdapter squareAdapter = new SquareAdapter(new Square(14.99, 27));

        payPalAdapter.process();
        stripeAdapter.process();
        squareAdapter.process();

        System.out.println("-".repeat(64));
        System.out.println();

        System.out.println("using a generic gateway adapter");
        GenericAdapter genericPayPalAdapter = new GenericAdapter(new PayPal(22.99, "person@example" +
                ".com"));
        GenericAdapter genericStripeAdapter = new GenericAdapter(new Stripe(42.99, "Alice Roberts",
                "1234" +
                "-5678-9012-3456", "01/2031"));
        GenericAdapter genericSquareAdapter = new GenericAdapter(new Square(14.99, 27));

        genericPayPalAdapter.process();
        genericStripeAdapter.process();
        genericSquareAdapter.process();

    }
}
