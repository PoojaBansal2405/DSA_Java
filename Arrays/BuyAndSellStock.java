public class BuyAndSellStock{
    public static void main(String args[]){
        int n = scn.nextInt();
        int[] prices = new int[n];
        int[] priceMax = new int[n];
        int[] profit = new int[n];
        int Max = Integer.MIN_VALUE;
        priceMax[ n - 1] = prices[n - 1];

        for(int i = prices.length - 2 ; i >= 0 ; i--){
            priceMax[i] = Math.max(prices[i] , priceMax[i+1]);
        }
        
        for(int i = 0 ; i < prices.length ; i++){
            profit[i] = priceMax[i] - prices[i];
        }

        for(int i = 0 ; i < prices.length ; i++){
            if(profit[i] > max){
                max = profit[i];
            }
            if(max<0){
                return 0;
            }
        }
        return max;
    }
}