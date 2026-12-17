public class DistinctSumRunner {

    public static int sumOfDistinct(int[] arr) {
        int n = arr.length;
        boolean[] seen = new boolean[n + 1];
        int sum = 0;

        for (int num : arr) {
            if (!seen[num]) {
                seen[num] = true;
                sum += num;
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        int[] sample1 = {5, 1, 2, 4, 6, 7, 3, 6, 7};
        int[] sample2 = {1, 1, 1};

        System.out.println(sumOfDistinct(sample1)); // Output: 28
        System.out.println(sumOfDistinct(sample2)); // Output: 1
    }
}
