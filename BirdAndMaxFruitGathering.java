import java.util.ArrayList;
import java.util.Arrays;

class BirdAndMaxFruitGathering {

    public static int maxFruits(ArrayList<Integer> arr, int m) {
        if (arr == null || arr.isEmpty() || m <= 0) {
            return 0;
        }

        int n = arr.size();
        int k = Math.min(n, m);

        long currentSum = 0L;
        for (int i = 0; i < k; i++) {
            currentSum += arr.get(i);
        }

        long maxSum = currentSum;
        for (int i = 1; i < n; i++) {
            currentSum += (long) arr.get((i + k - 1) % n) - arr.get(i - 1);
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }

        return (int) maxSum;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(2, 1, 3, 5, 0, 1, 4));
        System.out.println(maxFruits(list1, 3));

        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(1, 6, 2, 5, 3, 4));
        System.out.println(maxFruits(list2, 2));
    }
}
