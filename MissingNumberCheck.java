public class MissingNumberCheck {

    public static int missingNumber(int[] arr) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length + 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == mid + 1) {
                low = mid + 1;
            } else {
                ans = mid + 1;
                high = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] sample1 = {1, 2, 3, 4, 6, 7, 8};
        int[] sample2 = {1, 2, 3, 4, 5, 6, 8, 9};

        System.out.println(missingNumber(sample1)); // Output: 5
        System.out.println(missingNumber(sample2)); // Output: 7
    }
}