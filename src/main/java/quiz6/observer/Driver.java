package quiz6.observer;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Simple driver that randomly changes a stock's price and prints updates.
 */
public class Driver {

    public static void main(String[] args) throws InterruptedException {
        // Imitating vangard S&P 500 ETF with VOO symbol.
        Stock stock = new Stock("VOO", 100.0);
        
        // Register an observer to receive updates when the stock price changes.
        stock.addObserver(new StockObserver());

        // Randomly change the stock price 10 times.
        for (int i = 0; i < 10; i++) {
            // Calculate the new stock price.
            double delta = ThreadLocalRandom.current().nextDouble(-5.0, 5.0);
            
            // Calculate the next stock price.
            double nextPrice = Math.max(1.0, stock.getPrice() + delta);
            
            // Set the new stock price.
            stock.setPrice(nextPrice);
            
            // Sleep for 200 milliseconds to simulate the time it takes to update the stock price.
            Thread.sleep(200L);
        }
    }
}
