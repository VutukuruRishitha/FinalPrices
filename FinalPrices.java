import java.util.*;

public class FinalPrices {
    
    public static int[] finalPrices(int[] prices) {
        int n = prices.length;
        int[] answer = new int[n];
        Stack<Integer> stack = new Stack<>(); // store indices

        for (int i = 0; i < n; i++) {
            // Apply discount to all previous items where current price <= previous price
            while (!stack.isEmpty() && prices[i] <= prices[stack.peek()]) {
                int index = stack.pop();
                answer[index] = prices[index] - prices[i];
            }
            stack.push(i); // push current index to stack
        }

        // For remaining items in stack, no discount applies
        while (!stack.isEmpty()) {
            int index = stack.pop();
            answer[index] = prices[index];
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] prices1 = {8, 4, 6, 2, 3};
        int[] prices2 = {1, 2, 3, 4, 5};
        int[] prices3 = {10, 1, 1, 6};

        System.out.println(Arrays.toString(finalPrices(prices1))); // [4, 2, 4, 2, 3]
        System.out.println(Arrays.toString(finalPrices(prices2))); // [1, 2, 3, 4, 5]
        System.out.println(Arrays.toString(finalPrices(prices3))); // [9, 0, 1, 6]
    }
}