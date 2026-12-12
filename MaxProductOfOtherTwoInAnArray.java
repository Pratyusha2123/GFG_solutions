import java.util.HashMap;
import java.util.Map;

class MaxProductOfOtherTwoInAnArray {

    public static int findGreatest(int[] arr) {
        if (arr == null || arr.length < 3) {
            return -1;
        }

        int n = arr.length;
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : arr) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }

        int best = -1;

        for (int i = 0; i < n; i++) {
            long a = arr[i];
            for (int j = i + 1; j < n; j++) {
                long b = arr[j];
                long prod = a * b;

                if (prod > Integer.MAX_VALUE || prod <= best) {
                    continue;
                }

                int target = (int) prod;
                int count = freq.getOrDefault(target, 0);
                if (count == 0) {
                    continue;
                }

                int needed = 1;
                if (arr[i] == target) needed++;
                if (arr[j] == target) needed++;

                if (count >= needed) {
                    best = target;
                }
            }
        }

        return best;
    }

    public static void main(String[] args) {
        int[] arr1 = {10, 3, 5, 30, 35};
        System.out.println(findGreatest(arr1));

        int[] arr2 = {10, 2, 4, 30, 35};
        System.out.println(findGreatest(arr2));
    }
}
