import java.util.Arrays;

class MinimizeTheHeights {
    public static int getMinDiff(int[] arr, int k) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }

        int n = arr.length;
        Arrays.sort(arr);
        int ans = arr[n - 1] - arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] - k < 0) {
                continue;
            }

            int minH = Math.min(arr[0] + k, arr[i] - k);
            int maxH = Math.max(arr[i - 1] + k, arr[n - 1] - k);
            ans = Math.min(ans, maxH - minH);
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 5, 8, 10};
        System.out.println(getMinDiff(arr1, 2)); 

        int[] arr2 = {3, 9, 12, 16, 20};
        System.out.println(getMinDiff(arr2, 3)); 
    }
}
