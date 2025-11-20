package quiz6.observer;

import java.util.ArrayList;
import java.util.List;

public class Stock {
    private final String _symbol;
    private double _price;
    private final List<Observer> _observers = new ArrayList<>();

    public Stock(String symbol, double initialPrice) {
        this._symbol = symbol;
        this._price = initialPrice;
    }

    public String getSymbol() {
        return this._symbol;
    }

    public double getPrice() {
        return this._price;
    }

    // Register an observer to receive updates when the stock price changes.
    public void addObserver(Observer observer) {
        if (observer != null) {
            this._observers.add(observer);
        }
    }

    public void setPrice(double newPrice) {
        this._price = newPrice;
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer observer : this._observers) {
            observer.update(this._symbol, this._price);
        }
    }
}
