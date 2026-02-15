import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Stock {

    private final String ticker;
    private double price;
    private final List<Observer> observers;
    private final Random rng;

    public Stock(String ticker, double price) {
        this.ticker = ticker;
        this.price = price;
        this.observers = new ArrayList<>();
        this.rng = new Random();
    }

    public void addObserver(Observer observer) {
        this.observers.add(observer);
    }

    public void changePriceAtRandom() {
        // price changes won't be too dramatic,
        // we're not trying to model a market crash
        double priceChangeFactor = rng.nextDouble() + 0.5;
        double newPrice = this.getPrice() * priceChangeFactor;
        this.setPrice(newPrice);
    }

    public void setPrice(double price) {
        for (Observer ob : this.observers) {
            ob.update(this.ticker, price);
        }
        this.price = price;
    }

    public double getPrice() {
        return this.price;
    }

}
