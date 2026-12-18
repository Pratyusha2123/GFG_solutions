public class MinProductPairRunner {

    public static long printMinimumProduct(int[] arr) {
        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;

        for (int num : arr) {
            long val = num;
            if (val < min1) {
                min2 = min1;
                min1 = val;
            } else if (val < min2) {
                min2 = val;
            }
        }

        return min1 * min2;
    }

    public static void main(String[] args) {
        int[] sample1 = {2, 7, 3, 4};
        int[] sample2 = {198, 76, 544, 123, 154, 675};

        System.out.println(printMinimumProduct(sample1)); // Output: 6
        System.out.println(printMinimumProduct(sample2)); // Output: 9348
    }
}
