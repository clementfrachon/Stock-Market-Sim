package org.uob.a4;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * Represents a user's stock portfolio.
 * Manages owned stocks, balance, and buy/sell operations.
 */
public class Portfolio {

    protected String name;
    protected double balance;
    protected Map<String, OwnedStock> ownedStocks = new HashMap<>();//getTicker(?), OwnedStock

    public Portfolio(String name){
        //Constructs a new Portfolio with the given name and a default balance
        this.name = name;
        this.balance = 100000.00;//check
    }

    public String getName(){
        //Returns the name of the portfolio.
        return this.name;
    }

    public double getBalance(){
        //Returns the current available balance
        return this.balance;
    }

    public Map<String,OwnedStock> getOwnedStock(){
        //Returns the map of owned stocks
        return this.ownedStocks; //returns a map of ticker symbols to OwnedStock objects
    }

    public void buyStock(Stock stock, double amount){
        //Buys a specified amount of a stock. If the stock is already owned, increases the owned amount. If not, creates a new OwnedStock entry

        //String buyStockKey = ownedStocks.get(stock.getTicker());

        if (ownedStocks.get(stock.getTicker()) != null){//checks if the user already has the stock
            ownedStocks.get(stock.getTicker()).buyStock(amount);//if yes, increases amount
            balance -= stock.getPrice() * amount;//decrease balance
            //System.out.println("Successfully bought %s (%s): £%.2f", name, ticker, price);//also add amount bought
        }else{
            ownedStocks.put(stock.getTicker(), new OwnedStock(stock.getName(), stock.getTicker(), stock.getPrice(), stock.getTrend(), amount));//if no, creates a new entry
            balance -= stock.getPrice() * amount;//decrease balance
        }

        if (amount < 0 || balance < (stock.getPrice() * amount)){// check if amount is invalid or balance is insufficient
            throw new IllegalArgumentException("Error, amount is invalid or balance is insufficient");
        }

        //====================================
        //balance -= stock.getPrice() * amount;//decrease balance //check
        //====================================

        //Parameters:
        //stock - the stock to buy
        //amount - the number of shares to purchase
        //Throws:
        //IllegalArgumentException - if amount is invalid or balance is insufficient
    }

    public void sellStock(Stock stock, double amount){
        //Sells a specified amount of a stock. Updates balance and reduces the owned amount

        if (amount <= 0){//checks if the user has the stock or if the amount is valid
            throw new IllegalArgumentException("Error, amount is invalid");//if yes, error message
        }else if (ownedStocks.get(stock.getTicker()) == null || ownedStocks.get(stock.getTicker()).getAmount() < amount){
            throw new IllegalArgumentException("Error, no stocks or not enough stocks");
        }else{
            ownedStocks.get(stock.getTicker()).sellStock(amount);//if no, decreases amount
            balance += stock.getPrice() * amount;//increase balance
            checkZeroStock();
        }

        //====================================
        //balance += stock.getPrice() * amount;//increase balance
        //====================================

        //Parameters:
        //stock - the stock to sell
        //amount - the number of shares to sell
        //Throws:
        //IllegalArgumentException - if stock is not owned or amount is invalid
    }

    public void checkZeroStock(){
        //Removes any stocks from the portfolio that have zero or negative quantity. This is called after each sale to keep the portfolio clean

        // if (ownedStocks.get(stock.getTicker()).getAmount() <= 0){
        //     ownedStocks.remove(stock.getTicker());
        // }
        Iterator<String> iterator = ownedStocks.keySet().iterator();

        while (iterator.hasNext()){
            String ticker = iterator.next();
            if (ownedStocks.get(ticker).getAmount() <= 0){
                iterator.remove();
            }
        }
    }


    /**
     * Returns a formatted string representation of the portfolio,
     * including balance and owned stocks.
     *
     * @return string description of the portfolio
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Portfolio: ").append(name).append("\n");
        sb.append("Balance: $").append(String.format("%.2f", balance)).append("\n");
        sb.append("Owned Stocks:\n");

        if (ownedStocks.isEmpty()) {
            sb.append("  None\n");
        } else {
            for (Map.Entry<String, OwnedStock> entry : ownedStocks.entrySet()) {
                sb.append("  ").append(entry.getValue().toString()).append("\n");
            }
        }

        return sb.toString();
    }
}