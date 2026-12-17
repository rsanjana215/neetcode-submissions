class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;
        int[] suffixMax = new int[n];
        int max = Integer.MIN_VALUE;
        for(int i=n-1;i>=0;i--){
            if(prices[i] > max){
                max = prices[i];
            }
            suffixMax[i] = max;
        }

        int maxProfit = 0;
        for(int i=0;i<n;i++){
            int x = suffixMax[i] - prices[i];
            if(x > maxProfit){
                maxProfit = x;
            }
        }

        return maxProfit;
    }
}
