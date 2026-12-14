import java.util.Arrays;
import java.util.List;

class MaxValue {

    public static int maxVal(List<Integer> arr) {
        if (arr == null || arr.size() < 2) {
            return 0;
        }

        long maxDiff = Long.MIN_VALUE;
        long minDiff = Long.MAX_VALUE;

        int n = arr.size();
        for (int i = 0; i < n; i++) {
            long val = (long) arr.get(i) - i;
            if (val > maxDiff) {
                maxDiff = val;
            }
            if (val < minDiff) {
                minDiff = val;
            }
        }

        return (int) (maxDiff - minDiff);
    }

    public static void main(String[] args) {
        List<Integer> arr1 = Arrays.asList(9, 15, 4, 12, 13);
        System.out.println(maxVal(arr1));

        List<Integer> arr2 = Arrays.asList(3, 1, 2, 4);
        System.out.println(maxVal(arr2));
    }
}
