package DataStructure_java_dsa;
import java.util.*;



public class buy_sell_stock {
    public static void main(String[] args) {
//        int a[] = {7, 1, 5, 3, 6, 4};
        int a[] = {7,6,4,3,1};

//        int minPrice = Integer.MAX_VALUE;
//        int maxProfit = 0;
//
//        for (int i : prices) {     //price -> i
//            // update min price if current price is smaller
//            if (i < minPrice) {
//                minPrice = i;
//            }
//            // calculate profit
//            else if (i - minPrice > maxProfit) {
//                maxProfit = i - minPrice;
//            }
//        }
//
//        System.out.println("Maximum Profit = " + maxProfit);


        int ans = 0;

        for (int i=0; i<a.length;i++)
        {
            for (int j=i+1; j<a.length;j++)

            {
                int result = a[j]-a[i];
                if(result >0) {
                    if(result > ans) {
                        ans=result;
                    }
                }
            }

        }
        System.out.println(ans);
    }
}
