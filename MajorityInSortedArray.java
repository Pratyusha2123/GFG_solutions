class MajorityInSortedArray {
    public static boolean isMajority(int[] arr) {
        if (arr == null || arr.length == 0) {
            return false;
        }

        int n = arr.length;
        int candidate = arr[n / 2];
        int firstIdx = firstOccurrence(arr, candidate);

        int requiredOffset = n / 2;
        return firstIdx + requiredOffset < n && arr[firstIdx + requiredOffset] == candidate;
    }

    private static int firstOccurrence(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 3, 3, 3, 10};
        System.out.println(isMajority(arr1)); 

        int[] arr2 = {1, 1, 2, 4, 4, 4, 6, 6};
        System.out.println(isMajority(arr2)); 
    }
}
