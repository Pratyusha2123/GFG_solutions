import java.util.HashSet;
import java.util.Set;

public class ConsecutiveArrayCheck {

    public static boolean areConsecutives(int[] arr) {
        int n = arr.length;
        if (n == 1) {
            return true;
        }

        int min = arr[0];
        int max = arr[0];
        Set<Integer> seen = new HashSet<>(n * 2);

        for (int num : arr) {
            if (num < min) min = num;
            if (num > max) max = num;
            seen.add(num);
        }

        if (seen.size() != n || (long) max - min + 1 != n) {
            return false;
        }

        for (int target = min; target <= max; target++) {
            if (!seen.contains(target)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] sample1 = {5, 4, 2, 1, 3};
        int[] sample2 = {2, 1, 4};

        System.out.println(areConsecutives(sample1)); // Output: true
        System.out.println(areConsecutives(sample2)); // Output: false
    }
}
