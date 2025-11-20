package quiz6.observer;

/**
 * Observer that prints stock updates to the driver program along with price direction.
 */
public class StockObserver implements Observer {
    private Double _previousPrice = null;

    @Override
    public void update(String symbol, double price) {
        String direction = "same";
        if (this._previousPrice != null) {
            if (price > this._previousPrice) {
                direction = "up";
            } else if (price < this._previousPrice) {
                direction = "down";
            }
        }
        System.out.printf("%s price: %.2f (%s)%n", symbol, price, direction);
        this._previousPrice = price;
    }
}
