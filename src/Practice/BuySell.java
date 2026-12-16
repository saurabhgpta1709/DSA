package Practice;

public class BuySell {
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    }
    public static int maxProfit(int [] prices){
        int maxProfit = Integer.MIN_VALUE;
        int minPrice = prices[0];

        for (int i = 1; i < prices.length; i++) {
            minPrice = Math.min(prices[i],minPrice);
            maxProfit = Math.max((prices[i]-minPrice),maxProfit);
        }
        return maxProfit;
    }

}
