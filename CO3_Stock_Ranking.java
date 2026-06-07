import java.util.Arrays;
import java.util.Collections;

public class CO3_Stock_Ranking {

    public static void main(String[] args) {

        String[] stocks = {
                "AAPL", "MSFT", "GOOG", "AMZN", "TSLA"
        };

        Integer[] prices = {
                195, 420, 180, 170, 250
        };

        System.out.println("=== ALGOTRADE STOCK RANKING SYSTEM ===\n");

        System.out.println("Stocks Before Sorting:");
        for (int i = 0; i < stocks.length; i++) {
            System.out.println(stocks[i] + " : $" + prices[i]);
        }

        Arrays.sort(prices, Collections.reverseOrder());

        System.out.println("\nStocks Ranked by Price (Highest First):");

        for (int i = 0; i < prices.length; i++) {
            System.out.println("Rank " + (i + 1) + " -> $" + prices[i]);
        }

        System.out.println("\nHighest Stock Price : $" + prices[0]);

        System.out.println("\nTime Complexity:");
        System.out.println("Sorting : O(n log n)");
    }
}
