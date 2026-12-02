class MaxSubarraySumLimitedByX {
    public static int maxSum(int[] arr, int x) {
        if (arr == null || arr.length == 0 || x < 0) {
            return 0;
        }

        int n = arr.length;
        int left = 0;
        long currSum = 0L;
        long maxSum = 0L;

        for (int right = 0; right < n; right++) {
            currSum += arr[right];

            while (left <= right && currSum > x) {
                currSum -= arr[left];
                left++;
            }

            if (currSum <= x && currSum > maxSum) {
                maxSum = currSum;
            }
        }

        return (int) maxSum;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        System.out.println(maxSum(arr1, 11)); 

        int[] arr2 = {2, 4, 6, 8, 10};
        System.out.println(maxSum(arr2, 7));
    }
}
