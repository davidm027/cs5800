public class StockObserver implements Observer {

    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_BOLD = "\u001b[1m";
    private static final String ANSI_UNBOLD = "\u001b[22m";
    private static final String ANSI_RESET = "\u001B[0m";
    private Stock observedStock;

    public StockObserver(Stock stock) {
        this.observedStock = stock;
        stock.addObserver(this);
    }

    @Override
    public void update(String symbol, double price) {
        String ticker = ANSI_BOLD + symbol + ANSI_UNBOLD;
        double priceDifference = price - this.observedStock.getPrice();
        String changeColor = (priceDifference > 0) ? ANSI_GREEN : ANSI_RED;
        String changeDirection = (priceDifference > 0) ? "UP" : "DOWN";
        String change =
                changeColor + changeDirection + ANSI_RESET;
        System.out.println(ticker + "  " + String.format("%6.2f", price) + " " + change);
    }

}
