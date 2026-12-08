class MaxWeightedSumRotation {

    public static int maxSum(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int n = arr.length;
        long totalSum = 0L;
        long currVal = 0L;

        for (int i = 0; i < n; i++) {
            totalSum += arr[i];
            currVal += (long) i * arr[i];
        }

        long maxVal = currVal;

        for (int i = 1; i < n; i++) {
            currVal = currVal + totalSum - (long) n * arr[n - i];
            if (currVal > maxVal) {
                maxVal = currVal;
            }
        }

        return (int) maxVal;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 1, 2, 8};
        System.out.println(maxSum(arr1)); 

        int[] arr2 = {1, 2, 3};
        System.out.println(maxSum(arr2)); 

        int[] arr3 = {4, 13};
        System.out.println(maxSum(arr3));
    }
}

