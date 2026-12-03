/*
 * 1. I never needed to store the whole stream. Each tick updates running values: the count goes
 *    up by one, the price is added to the sum, and the price is compared to the current high and
 *    low. The average comes from sum / count, so only six variables are needed no matter how many
 *    ticks arrive.
 *
 * 2. Their Low would always print $0.00. No stock price is below 0, so the check
 *    price < lowestPrice is never true and lowestPrice never gets replaced.
 *
 * 3. The loop would keep using the same old data, so it would print the same price over and
 *    over while the tick count climbs. The monitor would never see any new prices.
 *
 * 4. Instance variables keep their values between calls to processTick. Local variables are
 *    created fresh and erased every time the method runs, so the high, low, sum and count
 *    would reset on every tick.
 *
 * 5. No. The median is the middle value when all prices are sorted, so you need every price
 *    you have seen. Any old price could end up being the middle one, so it cannot be found with
 *    a few tracking variables.
 */
public class MarketMonitor
{
    private double currentPrice;
    private double tickChange;
    private double highestPrice;
    private double lowestPrice;
    private int totalTicks;
    private double priceSum;

    public MarketMonitor()
    {
        currentPrice = 0;
        tickChange = 0;
        highestPrice = 0;
        lowestPrice = 0;
        totalTicks = 0;
        priceSum = 0;
    }

    public void processTick(double price)
    {
        if (totalTicks == 0)
        {
            tickChange = 0;
        }
        else
        {
            tickChange = price - currentPrice;
        }

        currentPrice = price;
        totalTicks++;
        priceSum += currentPrice;

        if (totalTicks == 1)
        {
            highestPrice = currentPrice;
            lowestPrice = currentPrice;
        }
        else if (currentPrice > highestPrice)
        {
            highestPrice = currentPrice;
        }
        else if (currentPrice < lowestPrice)
        {
            lowestPrice = currentPrice;
        }
    }

    public double getCurrentPrice()
    {
        return currentPrice;
    }

    public double getHighestPrice()
    {
        return highestPrice;
    }

    public double getLowestPrice()
    {
        return lowestPrice;
    }

    public int getTotalTicks()
    {
        return totalTicks;
    }

    public double getAveragePrice()
    {
        if (totalTicks == 0)
        {
            return 0.0;
        }
        return priceSum / totalTicks;
    }

    public String toString()
    {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}