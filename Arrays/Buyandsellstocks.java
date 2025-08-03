/**
 * Buyandsellstocks
 */
public class Buyandsellstocks {
    public static void profitcal(int prices[]){
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        
        for (int i=0;i<prices.length;i++) {
            minPrice = Math.min(prices[i], minPrice);
            maxProfit = Math.max(maxProfit, prices[i] - minPrice);
        }
        
            System.out.println(maxProfit);
    }

    public static void main(String[] args) {
        int prices[]={5, 4, 3, 2, 1};
        profitcal(prices);
    }
}