public class MarketRunner {
    public static void main(String[] args) {
        PriceFeed feed = new PriceFeed("AAPL");
        MarketMonitor market = new MarketMonitor();
        int count = 0;
        try {
            while(count != 50) {
                double price = feed.fetchPrice();
                market.processTick(price);
                System.out.println(market);
                Thread.sleep(5000);
                count++;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}