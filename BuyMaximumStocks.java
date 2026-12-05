import java.util.Arrays;

class BuyMaximumStocks {
    public static int buyMaximumProducts(int k, int[] price) {
        if (price == null || price.length == 0 || k <= 0) {
            return 0;
        }

        int n = price.length;
        int[][] items = new int[n][2];
        for (int i = 0; i < n; i++) {
            items[i][0] = price[i];
            items[i][1] = i + 1; 
        }

        Arrays.sort(items, (a, b) -> Integer.compare(a[0], b[0]));

        long remainingBudget = k;
        long totalStocks = 0L;

        for (int i = 0; i < n; i++) {
            long unitPrice = items[i][0];
            long maxForDay = items[i][1];

            if (unitPrice <= 0) {
                totalStocks += maxForDay;
                continue;
            }

            if (remainingBudget < unitPrice) {
                break;
            }

            long canBuy = Math.min(maxForDay, remainingBudget / unitPrice);
            totalStocks += canBuy;
            remainingBudget -= canBuy * unitPrice;
        }

        return (int) totalStocks;
    }

    public static void main(String[] args) {
        int[] price1 = {10, 7, 19};
        System.out.println(buyMaximumProducts(45, price1)); 

        int[] price2 = {7, 10, 4};
        System.out.println(buyMaximumProducts(100, price2));
    }
}