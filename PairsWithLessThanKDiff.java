import java.util.Arrays;

class PairsWithLessThanKDiff {
    public static int countPairs(int[] arr, int k) {
        if (arr == null || arr.length < 2 || k <= 0) {
            return 0;
        }

        Arrays.sort(arr);
        int n = arr.length;
        int left = 0;
        long pairCount = 0L;

        for (int right = 1; right < n; right++) {
            while (left < right && (long) arr[right] - arr[left] >= k) {
                left++;
            }
            pairCount += (right - left);
        }

        return (int) pairCount;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 10, 4, 2};
        System.out.println(countPairs(arr1, 3)); 

        int[] arr2 = {2, 3, 4};
        System.out.println(countPairs(arr2, 5)); 
    }
}
