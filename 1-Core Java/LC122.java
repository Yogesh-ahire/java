import java.util.ArrayList;

public class LC122 {
    public static void main(String[] args) {
        int prices[] = {1,2,3,4,5};
        int minPrice = Integer.MAX_VALUE;
        ArrayList<Integer> maxProfit = new ArrayList<>();

        for (int i = 0; i < prices.length; i++) {  
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                maxProfit.add(prices[i] - minPrice);
                 minPrice = prices[i];
                }
        }
         int sum = maxProfit.stream()
                .mapToInt(i -> i)
                .sum();

        System.out.println(sum);

    }

      
}
    
