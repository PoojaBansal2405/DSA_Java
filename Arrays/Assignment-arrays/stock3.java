public class stock3{
    public static void main(String[] args){
}

//brute force
public static int maxProfit(int[] prices){
    int n = prices.length;

    int maxProfit = 0;
    for(int i = 0 ; i < n-1 ; i++){
        for(int j = i+1 ; j < n ; j++){
           int  profit = prices[j] - prices[i];
            if(profit > maxProfit){
                maxProfit = profit;
            }
        }
    }
        return maxProfit;
}


//optimised
    public static int maxProfit(int[] prices){
         int buyingPrice = Integer.MAX_VALUE;
         int profit = 0 ;
         int maxProfit = 0;
         for(int i = 0 ; i < prices.length ; i++){
            if(buyingPrice > prices[i]){
                 buyingPrice = prices[i];
                
            }else{
                profit = prices[i] - buyingPrice;
                 maxProfit = Math.max(profit , maxProfit);
            }
         }
         return maxProfit;
    }
}