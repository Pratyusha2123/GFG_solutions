class KadanesAlgorithm {
    public static int maxSubarraySum(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int currSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currSum = Math.max(arr[i], currSum + arr[i]);
            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr1 = {2, 3, -8, 7, -1, 2, 3};
        System.out.println(maxSubarraySum(arr1)); 

        int[] arr2 = {-2, -4};
        System.out.println(maxSubarraySum(arr2)); 

        int[] arr3 = {5, 4, 1, 7, 8};
        System.out.println(maxSubarraySum(arr3)); 
    }
}
