package org.uob.a4;

/**
 * Represents a stock that has been delisted from the market.
 * Extends the {@code Stock} class and adds delisting-related state.
 */
public class DelistedStock extends Stock{

    protected boolean delisted;//for checking if a stock is delisted
    protected int delistedTick;//for recording the tick when a stock is delisted

    DelistedStock(String name, String ticker, double delistedPrice, double trend){
        super(name, ticker, delistedPrice, trend);
        this.delisted = true;
//        this.delistedTick = -1; // mark not yet delisted - keep an eye

        // this.name = delistedStock.getName();
        // this.ticker = delistedStock.getTicker();
        // this.price = delistedStock.setPrice(this.delistedPrice); // keep an eye on this
        // this.trend = delistedStock.getTrend();
    }

    public void delistStock(int currentTick){//currentTick - the tick number when the stock was delisted
        //Marks the stock as delisted and records the tick at which delisting occurred
        this.delisted = true;
        this.delistedTick = currentTick;
        //code incomplete
    }

    public boolean isDelisted(){//Returns whether the stock has been delisted
        return delisted;
    }

    public int getDelistedTick(){//Returns the tick at which the stock was delisted
        return this.delistedTick;//check, seems incorrect
    }

}