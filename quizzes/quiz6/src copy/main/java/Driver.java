public class Driver {
    public static void main(String[] args) {
        Stock nvda = new Stock("NVDA", 178.88);
        StockObserver observer = new StockObserver(nvda);

        System.out.println("\u001b[1mNVDA\u001B[0m  178.88 (start)");

        nvda.changePriceAtRandom();
        nvda.changePriceAtRandom();
        nvda.changePriceAtRandom();
        nvda.changePriceAtRandom();
        nvda.changePriceAtRandom();
    }
}
