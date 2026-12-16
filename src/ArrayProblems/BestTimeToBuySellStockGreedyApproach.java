package ArrayProblems;
/********************************************Problem Statement**********************************************
Best Time to Buy and Sell Stock (LeetCode 121)
Difficulty: Easy
Companies: Amazon, Google, Microsoft, Meta, Apple, Walmart, Adobe, PayPal, PhonePe, Flipkart, BrowserStack, D. E. Shaw

You are given an array where each element represents the stock price on a particular day.
You can:
Buy only one stock.
Sell only one stock.
You must buy before selling.

Return the maximum profit you can make.
If no profit is possible, return 0.

Example
Input:
prices = [7,1,5,3,6,4]
Output:
5
Explanation
Buy at price = 1
Sell at price = 6
Profit = 6 - 1 = 5
 */
public class BestTimeToBuySellStockGreedyApproach {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            // Update minimum price
            if (price < minPrice) {
                minPrice = price;
            }
            // Calculate profit
            int profit = price - minPrice;
            // Update max profit
            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }
        return maxProfit;
    }

//    public int maxProfit(int[] prices) {
//        int minPrice = prices[0];
//        int maxProfit = 0;
//        for (int i = 1; i < prices.length; i++) {
//            minPrice = Math.min(minPrice, prices[i]);
//            maxProfit = Math.max(maxProfit,
//                    prices[i] - minPrice);
//        }
//        return maxProfit;
//    }

    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    }
}
