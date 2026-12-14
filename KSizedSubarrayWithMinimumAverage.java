class KSizedSubarrayWithMinimumAverage {

    public static int leastAvg(int k, int[] arr) {
        if (arr == null || arr.length == 0 || k <= 0 || k > arr.length) {
            return -1;
        }

        int n = arr.length;
        long currentSum = 0L;

        for (int i = 0; i < k; i++) {
            currentSum += arr[i];
        }

        long minSum = currentSum;
        int minStartIdx = 0;

        for (int i = k; i < n; i++) {
            currentSum += (long) arr[i] - arr[i - k];
            int startIdx = i - k + 1;
            if (currentSum < minSum) {
                minSum = currentSum;
                minStartIdx = startIdx;
            }
        }

        return minStartIdx + 1;
    }

    public static void main(String[] args) {
        int[] arr1 = {30, 20, 10};
        System.out.println(leastAvg(1, arr1));
        System.out.println(leastAvg(2, arr1));
    }
}
