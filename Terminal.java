package org.uob.a4;

import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * The {@code Terminal} class handles the core simulation logic for the stock trading program.
 * It manages commands, portfolio actions, stock price updates, and file I/O for saving/loading stock data.
 *
 * Supported commands include: buy, sell, delist, help, view, portfolio, history, graph, load, save, and tick.
 */
public class Terminal {

    protected Portfolio portfolio;//sets up a portfolio placeholder within this program
    protected Map<String, Stock> currStocks = new HashMap<>();//used to load stocks using their tickers, use 'load' to fill the hashmap
    protected Map<String, List<Double>> history = new HashMap<>();//used to keep price history of every stock
    protected int tick = 0;//program starts at tick 0
    protected Map<String, Double> alertPrice = new HashMap<>();//for alerts

    public Terminal(){
        this.portfolio = new Portfolio("Default");//"default" is a placeholder
        this.currStocks = new HashMap<>();
        this.history = new HashMap<>();
        this.tick = 0;
        this.alertPrice = new HashMap<>();
    }

    public String start(){
        //Starts the trading terminal session.

        return String.format("LOADING TRADING TERMINAL FOR %s =======\n", portfolio.getName());

        //Returns:
        // welcome message with portfolio name
    }

    public String executeCommand(String[] command){
        //Executes the user's command by routing it to the appropriate handler
        // return this.command;

        //Parameters:
        //command - an array of words from user input
        //Returns:
        //the result of executing the command

        // if (command.length == 0){//for when the user only presses enter
        //     return tick(command);//adding "" or command.length to the switch statement returns an error, so this is done here
        // }

        String input = command[0].toLowerCase();//treats the first word entered by the user

        switch (input){
            case "buy":
                return buy(command);
            case "sell":
                return sell(command);
            case "delist":
                return delist(command);
            case "help":
                return help(command);
            case "view":
                return view(command);
            case "portfolio":
                return portfolio(command);
            case "history":
                return history(command);
            case "graph":
                return graph(command);
            case "load":
                return load(command);
            case "save":
                return save(command);
            case "tick", "t":
                return tick(command);
            case "alert":
                return alert(command);//to be added
            case "movingaverage":
                return movingAverage(command);//to be added
            default:
                return "Invalid command";
        }
    }

    public String buy(String[] command){
        //Handles the buy command. Buys a specified amount of stock and adds it to the portfolio
        //buy <ticker> <amount>: Buys a specific amount stock at the current price (e.g., ’buy HEX 100’)
        //Calls portfolio.buyStock(stock, amount)
        //Deducts balance

        if (command.length == 1){//add explanation
            return "Invalid input";
        }

        //buy <ticker> <amount>
        String ticker = command[1].toLowerCase();//<ticker>
        double amount = Double.parseDouble(command[2]);//<amount> - turns the string into a double

        Stock stock = currStocks.get(ticker);

        if (stock == null){
            return "Stock not found or incorrect amount";
        }else{
            portfolio.buyStock(stock, amount);
            return "Bought " + stock.toString();
        }

        //Parameters:
        //command - array containing the ticker and amount
        //Returns:
        //success or error message
    }

    public String sell(String[] command){
        //Handles the sell command. Sells a specified amount of stock from the portfolio
        //sell <ticker> <amount>: Sells a specific amount stock at the current price (e.g., ’sell HEX 100’)
        //Calls portfolio.sellStock(stock, amount)
        //Increases balance

        if (command.length == 1){//add explanation
            return "Invalid input";
        }

        //sell <ticker> <amount>
        String ticker = command[1].toLowerCase();//<ticker>
        double amount = Double.parseDouble(command[2]);//<amount> - turns the string into a double

        Stock stock = currStocks.get(ticker);

        if (stock == null){
            return "Stock not found or incorrect amount";
        }else{
            portfolio.sellStock(stock, amount);
            return "Sold " + stock.toString();
        }

        //Parameters:
        //command - array containing the ticker and amount
        //Returns:
        //success or error message
    }

    public String delist(String[] command){
        //Delists a stock from the market
        //delist <ticker>: Delist or remove a stock from the stock market (e.g., ’delist HEX’)
        //Turns a Stock into a DelistedStock (probably sets isDelisted=true)

        if (command.length == 1){//explain
            return "Invalid input";
        }

        //delist <ticker>
        String ticker = command[1].toLowerCase();//<ticker>

        Stock stock = currStocks.get(ticker);

        if (stock == null){
            return "Stock not found or incorrect amount";
        }else{
            DelistedStock delisted = new DelistedStock(stock.getName(), stock.getTicker(), stock.getPrice(), stock.getTrend());
            currStocks.put(ticker, delisted);
            return "Delisted " + stock.getName();
        }

        // Stock.delistStock(command);

        //Parameters:
        //command - array containing the ticker
        //Returns:
        //confirmation or error message
    }

    public String help(String[] command){
        //Provides usage instructions for available commands
        // return "help message";
        //there is a general "help" option and then "help" followed by an instruction, gives information about the instruction
        //help | help <topic>: Provide general help or help on a specific topic
        //General list if no topic
        //Specific usage string if topic matches

        if (command.length == 1){//explain
            return "Please use: help <topic> for more information. Possible topics are: buy, sell, delist, help, view, portfolio, history, graph, load, save, alert, average, tick and t";
        }else{
            String help = command[1].toLowerCase();//<ticker>
            switch (help){
                case "buy":
                    return "buy <ticker> <amount>: Buys a specific amount stock at the current price (e.g., ’buy HEX 100’) - ticker refers to the short code used to refer to a stock, e.g. HEX or SZN";
                case "sell":
                    return "sell <ticker> <amount>: Sells a specific amount stock at the current price (e.g., ’sell HEX 100’)";
                case "delist":
                    return "delist <ticker>: Delist or remove a stock from the stock market (e.g., ’delist HEX’)";
                case "view":
                    return "view | view <ticker>: View information about all stocks or a specific stock (e.g., ’view HEX’)";
                case "portfolio":
                    return "portfolio: Displays the users portfolio, including their name, balance and stocks owned (e.g. ’portfolio’)";
                case "history":
                    return "history <ticker>: Displays the price history of the selected stock (e.g., ’history <HEX>’)";
                case "graph":
                    return "graph <ticker>: Displays a bar graph of the price history of the selected stock (e.g., ’graph <HEX>’)";
                case "load":
                    return "load <filename>: Load stock information from a csv file (e.g., ’load data.txt’)";
                case "save":
                    return "save <filename>: Save current stock information to a csv file (e.g., ’save data.txt’)";
                case "tick", "t":
                    return "<tick> | <t> | <pressing enter>: Advances the simulation by one tick - a tick is one ’turn’ in the simulation - not related to ticker";
                case "alert":
                    return "alert <ticker> <price>: Creates an alert that will be triggered if a stock price falls below the given price (e.g. ’alert HEX 100>)";
                case "movingaverage":
                    return "movingaverage <ticker> <ticks>: Displays the moving average for a specific stock over the specific number of ticks (e.g. ’movingaverage HEX 7’)";
                default:
                    return "Type a correct command";
            }

            //Parameters:
            //command - optional array with specific topic
            //Returns:
            //help message
        }
    }

    public String view(String[] command){
        //Views information about all stocks or a specific stock
        //view | view <ticker>: View information about all stocks or a specific stock (e.g., ’view HEX’)
        //Prints all market stocks, or just one if ticker is given



        if (command.length == 1){
            StringBuilder stringbuilder = new StringBuilder();

            for (Stock stock2 : currStocks.values()){//runs throudh every entry in currStock (which contains all current stocks) - stock2 to avoid colliding with the previous 'stock'
                stringbuilder.append(stock2.toString()).append("\n");
            }
            return stringbuilder.toString();

        }else{
            String ticker = command[1].toLowerCase();//<ticker>
            Stock stock = currStocks.get(ticker);

            if (stock == null){
                //general view, returns information on all stocks
                return "Stock not found";
            }else{
                //returns information about a specified stock
                return stock.toString();
            }
        }

        //Parameters:
        //command - optional array with a ticker
        //Returns:
        //stock information
    }

    public String portfolio(String[] command){
        //Displays the current contents of the user's portfolio
        //portfolio: Displays the users portfolio, including their name, balance and stocks owned (e.g. ’portfolio’)
        //Calls portfolio.toString()

        return portfolio.toString();//portfolio has been defined at the beginning

        //Parameters:
        //command - should be just ["portfolio"]
        //Returns:
        //portfolio summary
    }

    public String history(String[] command){
        //Displays the price history for a given stock
        //history <ticker>: Displays the price history of the selected stock (e.g., ’history <HEX>’)
        //Prints the list of past prices from Stock.priceHistory

        if (command.length == 1){
            return "Invalid command";
        }

        String ticker = command[1].toLowerCase();//<ticker>

        List<Double> priceHistory = history.get(ticker);//gets the price history from 'history' (set at the beginning)

        if (priceHistory == null || priceHistory.isEmpty()){//checks for elements
            return "No history";
        }else{
            return priceHistory.toString();//toString() is necessary to avoid output errors
        }

        //Parameters:
        //command - array containing a ticker
        //Returns:
        //list of previous prices
    }

    public String graph(String[] command){
        //Draws a simple text-based graph of price history
        //graph <ticker>: Displays a bar graph of the price history of the selected stock (e.g., ’graph <HEX>’)
        //ASCII bars representing history values

        if (command.length == 1){
            return "Invalid";
        }

        String ticker = command[1].toLowerCase();//<ticker>
        Stock stock = currStocks.get(ticker);

        List<Double> priceHistory = history.get(ticker);//gets the price history from 'history' (set at the beginning)

        if (stock == null){
            return "Stock not found";
        }else{
            StringBuilder stringbuilder = new StringBuilder();
            for (double price : priceHistory){//goes through every price in priceHistory and prints out the bars for every one of them
                int graphBar =  Double.valueOf(price / 2).intValue();//scale down so bars aren’t huge

                for (int i = 0; i < graphBar; i++){
                    stringbuilder.append("#");//print '#' as many times as needed to match the price
                }

                stringbuilder.append(String.format(" %.2f", price));//show price next to bar - removes the need for inaccurate legends
                stringbuilder.append("\n");
            }

            return stringbuilder.toString();
        }

        //Parameters:
        //command - array containing a ticker
        //Returns:
        //ASCII bar chart representing price history
    }

    public String load(String[] command){
        //Loads stock data from a CSV file into the terminal. Format: ticker, name, price, trend
        //load <filename>: Load stock information from a csv file (e.g., ’load data.txt’)
        //Reads stocks from CSV file

        if (command.length == 1){
            return "Error, no filename";
        }

        String file = command[1];//filename

        try (BufferedReader reader = new BufferedReader(new FileReader(file))){//reads the file
            String line;
            while ((line = reader.readLine()) != null){//creates a new entry for every line (stock) in file
                String[] section = line.split(",");//sections are split with ',' eg. HEX, HexCorp, 92.40, 0.0

                //format: HEX, HexCorp, 92.40, 0.0 --> <ticker> <name> <price> <trend>
                String ticker = section[0].toLowerCase();
                String name = section[1];
                double price = Double.parseDouble(section[2]);
                double trend = Double.parseDouble(section[3]);

                Stock stock = new Stock(name, ticker, price, trend);//creates new stock
                currStocks.put(ticker, stock);

                List<Double> priceHistory = history.get(ticker);
                if (priceHistory == null){
                    history.put(ticker, new ArrayList<Double>());
                    history.get(ticker).add(price);
                }
            }

            return "File loaded successfully";

        }catch (FileNotFoundException e){
            return "File not found";
        }catch (IOException e){
            return "Couldn't read file";
        }
    }

    // Path file = Paths.get("/jupyter/work/oop_resit/oop_2024_part4_template/src/org/uob/a4/%s.txt", command);
    // //this code was initially written in jupyter, a browser IDE, other file paths include:
    // //"/jupyter/work/oop_resit/oop_2024_part4_template/src/org/uob/a4/stockData.txt"
    // //"/jupyter/work/oop_resit/oop_2024_part4_template/data.txt" - this is a sample CSV
    // //"/jupyter/work" is the jupyter path, this code will have a different starting path, the rest should be the same

    //Parameters:
    //command - array containing the filename
    //Returns:
    //success or error message



    public String save(String[] command){
        //Saves current stock data to a CSV file
        //save <filename>: Save current stock information to a csv file (e.g., ’save data.txt’)
        //Writes stocks to CSV file

        if (command.length == 1){
            return "Error, no filename";
        }

        String file = command[1];//filename

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))){//writes the file
            for (Stock stock : currStocks.values()){//writes down stock information for every stock
                writer.write(String.format("%s,%s,%.2f,%.2f", stock.getTicker().toUpperCase(), stock.getName(), stock.getPrice(), stock.getTrend()));
                writer.newLine();
            }

            return "File saved successfully";

        }catch (FileNotFoundException e){
            return "File not found";
        }catch (IOException e){
            return "Error";
        }

        //Parameters:
        //command - array containing the filename
        //Returns:
        //success or error message
    }

    public String tick(String[] command){
        //Advances the simulation by one tick. Updates stock prices, owned stock values, and price history.
        //<tick> | <t> | <pressing enter>: Advances the simulation by one tick
        //Advances simulation 1 tick (updates stock prices & histories)

        tick += 1;

        for (Stock stock : currStocks.values()){//updates price for every stock in currStocks (defined at the beginning)
            double currPrice = stock.getPrice();
            double trend = stock.getTrend();

            double randomFactor = (Math.random() - 0.5) * 0.1;//used to simulate the randomness of markets, generates a number between 0.0 and 1.0
            //substract 0.5 to give a 50/50 chance of positive or negative growth, then reduce the impact (*0.1)
            double newPrice = currPrice * (1 + randomFactor + (trend * 0.01));//updates the price based on the trend, trend is multiplied by 0.1 to ensure no negatives and only small price changes
            stock.setPrice(newPrice);//updates stock price

            // //prevents negative prices
            // if (newPrice < 0){
            //     newPrice = 0;
            // }


            //save price to history
            if (!history.containsKey(stock.getTicker())){//creates new entry if history is empty
                history.put(stock.getTicker(), new ArrayList<>());
            }
            history.get(stock.getTicker()).add(newPrice);//otherwise adds a new entry


            String ticker = stock.getTicker().toLowerCase();

            if (alertPrice.containsKey(ticker) && newPrice <= alertPrice.get(ticker)){//used for price alert
                return String.format("%s has dropped below the alert threshold", ticker);
            }

        }

        return tick + ": Tick passed. Simulation updated.";

        //Parameters:
        //command - should be ["tick"] or ["t"]
        //Returns:
        //tick summary message
    }

    public String alert(String[] command){
        //     alert <ticker> <price>: Creates an alert that will be triggered if a stock price falls below the given price (e.g. ’alert HEX 100>)
        //     tore an alert (e.g. in a Map<String, Double>)
        //     On each tick, check if stock.getPrice() <= alertPrice

        if (command.length < 3){
            return "Error";
        }

        String ticker = command[1].toLowerCase();//<ticker>
        double alert = Double.parseDouble(command[2]);
        Stock stock = currStocks.get(ticker);

        if (stock == null){
            return "Stock not found";
        }else{
            alertPrice.put(ticker, alert);
            return "Success";
        }
    }

    public String movingAverage(String[] command){
        //     movingaverage <ticker> <ticks>: Displays the moving average for a specific stock over the specific number of ticks (e.g. ’movingaverage HEX 7’ - average over last 7 ticks)
        //     Calculate average of last N prices in priceHistory

        if (command.length < 3){
            return "Error";
        }

        String ticker = command[1].toLowerCase();//<ticker>
        double ticks = Double.parseDouble(command[2]);
        Stock stock = currStocks.get(ticker);
        List<Double> priceHistory = history.get(ticker);

        if (stock == null){
            return "Stock not found";
        }else if (ticks <= 0){
            return "Incorrect number of ticks";
        }else if (priceHistory == null || priceHistory.size() < ticks){
            return "Not enough data";
        }else{
            double sum = 0;
            int intTicks = (int) ticks;
            int start = priceHistory.size() - intTicks;

            for (int i = start; i < priceHistory.size(); i++) {
                sum += priceHistory.get(i);
            }
            return String.format("Moving average: $%.2f", sum / ticks);
        }
    }
}