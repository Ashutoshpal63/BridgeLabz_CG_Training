package Bridge_lab.Day5;

public class stock_price_single_buy_then_sell_best_profit {
    public static void main(String[] args){
        int[] price={70,15,50,30,65,40};
        int minPrice=price[0];
        int maxProfit=0;
        int buy=0;
        int sell=0;
        for(int i=1;i<6;i++){
            int profit=price[i]-minPrice;
            if(profit>maxProfit){
                maxProfit=profit;
                buy=price[i];
                sell=price[i];
            }
            if(price[i]<minPrice){
                minPrice=price[i];
            }
        }
        System.out.printf("Best Trade Profit: Rs %d (Buy @ Rs %d, Sell @ Rs %d",maxProfit,buy,sell);
    }
}
