package org.uob.a4;

/**
 * Represents a stock available in the trading system.
 * Contains information such as name, ticker symbol, price, and market trend.
 */
public class Stock {

    protected String name;
    protected String ticker;
    protected double price;
    protected double trend;

    Stock(String name, String ticker, double startingPrice, double trend){
        this.name = name; //HexCorp
        this.ticker = ticker; //HEX
        this.price = startingPrice; //92.40 - keep an eye on this
        this.trend = trend; //eg. -1.0, 0.0, 1.0
        //this.price = startingPrice;
    }

    public String getName(){
        //Returns the name of the stock
        return this.name;
    }

    public String getTicker(){
        //Returns the ticker symbol of the stock
        return this.ticker;
    }

    public double getPrice(){
        //Returns the current price of the stock
        return this.price;
    }

    public double getTrend(){
        //Returns the price trend of the stock (-1.0 or 1.0)
        return this.trend;
    }

    public void setPrice(double price){
        this.price = price;
    }

    /**
     * Returns a string representation of the stock, including its name, ticker, and price.
     *
     * @return formatted string showing stock details
     */
    @Override
    public String toString() {
        return String.format("%s (%s): $%.2f", name, ticker, price);
    }

    // test block
    // public static void main(String[] args) {
    //     Stock s = new Stock("HexCorp", "HEX", 92.40, 1.0);
    //     System.out.println(s);
    // }
}
//    test cases
//    String name = "HexCorp";
//    String ticker = "HEX";
//    double startingPrice = 92.40;
//    double price = 93.00;
//    double trend = 0.0;

//portfolio.buy("HEX", 100);
//portfolio.sell("HEX", 50);
