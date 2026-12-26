class Solution {
    public int maxProfit(int[] prices) {
    
    //     int maxProfit=0;    
    //     for(int i = 0 ; i<prices.length ; i++){
    //         for(int j = i+1 ; j<prices.length ; j++){
    //             int profit=0 ;
    //             if(prices[i]<prices[j]){
    //              profit = prices[j]-prices[i];
    //             }
    //             if(profit>maxProfit){
    //                 maxProfit = profit;
    //             }
    //         }
    //     }
    //    return maxProfit; 
      
    // Optimized 
    int minPrice = prices[0];
    int maxProfit = 0;

    for(int i = 0 ; i < prices.length ; i++){
        int profit  = prices[i]-minPrice;
        if(profit>maxProfit){
            maxProfit=profit;
        }
        if(prices[i]<minPrice){
            minPrice=prices[i];
        }


    }
    return maxProfit;

    }
}
