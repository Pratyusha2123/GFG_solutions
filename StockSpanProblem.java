import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

class StockSpanProblem {
    public static ArrayList<Integer> calculateSpan(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new ArrayList<>();
        }

        int n = arr.length;
        ArrayList<Integer> span = new ArrayList<>(n);
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                stack.pop();
            }

            int currentSpan = stack.isEmpty() ? (i + 1) : (i - stack.peek());
            span.add(currentSpan);
            stack.push(i);
        }

        return span;
    }

    public static void main(String[] args) {
        int[] arr1 = {100, 80, 90, 120};
        System.out.println(calculateSpan(arr1)); 

        int[] arr2 = {10, 4, 5, 90, 120, 80};
        System.out.println(calculateSpan(arr2)); 
    }
}
