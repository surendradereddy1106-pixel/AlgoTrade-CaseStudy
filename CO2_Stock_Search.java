import java.util.Arrays;

public class CO2_Stock_Search {

    static int binarySearch(String[] stocks, String key) {

        int low = 0;
        int high = stocks.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            int result = key.compareToIgnoreCase(stocks[mid]);

            if (result == 0)
                return mid;
            else if (result > 0)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;
    }

    public static void main(String[] args) {

        String[] stocks = {
                "AAPL",
                "AMZN",
                "GOOG",
                "META",
                "MSFT",
                "NFLX",
                "TSLA"
        };

        Arrays.sort(stocks);

        String searchStock = "MSFT";

        System.out.println("=== ALGOTRADE STOCK SEARCH SYSTEM ===\n");

        System.out.println("Available Stocks:");

        for (String stock : stocks) {
            System.out.println(stock);
        }

        System.out.println("\nSearching for: " + searchStock);

        int result = binarySearch(stocks, searchStock);

        if (result != -1)
            System.out.println("\nStock Found at Index " + result);
        else
            System.out.println("\nStock Not Found");

        System.out.println("\nTime Complexity:");
        System.out.println("Binary Search : O(log n)");
    }
}
