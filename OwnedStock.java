package org.uob.a4;

/**
 * Represents a stock currently owned in a portfolio.
 * Extends {@code Stock} by adding an owned amount and related operations.
 */
public class OwnedStock extends Stock{

    protected double amount;

    public OwnedStock(String name, String ticker, double startingPrice, double trend, double amount){
        super(name, ticker, startingPrice, trend);
        this.amount = amount;
        // this.name = name;
        // this.ticker = ticker;
        // this.startingPrice = startingPrice;
        // this.trend = trend;
        // this.amount = amount;
    }

    public double getAmount(){
        //Returns the current amount of shares owned
        return this.amount;
    }

    public void buyStock(double amount){//amount - the number of shares to buy
        //Increases the number of shares owned by a specified amount
        this.amount += amount;
    }

    public void sellStock(double amount){//amount - the number of shares to sell
        //Decreases the number of shares owned by a specified amount
        this.amount -= amount;
    }

    public double getTotalValue(){//check for price, doesnt necessarily need arguments in the brackets
        //Calculates the total value of the owned stock based on current price
        return getPrice() * this.amount;
    }


    /**
     * Returns a string representation of the owned stock, including
     * the number of shares owned and total value.
     *
     * @return string description of the stock and ownership
     */
    @Override
    public String toString() {
        return super.toString()
                + String.format(" | Owned: %.2f shares | Total Value: $%.2f", amount, getTotalValue());
    }
}