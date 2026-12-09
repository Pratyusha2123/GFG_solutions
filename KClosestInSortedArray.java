import java.util.ArrayList;

class KClosestInSortedArray {

    public static ArrayList<Integer> printKClosest(int[] arr, int k, int x) {
        ArrayList<Integer> result = new ArrayList<>(k);
        if (arr == null || arr.length == 0 || k <= 0) {
            return result;
        }

        int n = arr.length;
        int low = 0, high = n;

        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        int left = low - 1;
        int right = low;

        if (right < n && arr[right] == x) {
            right++;
        }

        while (result.size() < k && (left >= 0 || right < n)) {
            if (left < 0) {
                result.add(arr[right++]);
            } else if (right >= n) {
                result.add(arr[left--]);
            } else {
                long rightDist = (long) arr[right] - x;
                long leftDist = (long) x - arr[left];
                if (rightDist <= leftDist) {
                    result.add(arr[right++]);
                } else {
                    result.add(arr[left--]);
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 3, 4, 10, 12};
        System.out.println(printKClosest(arr1, 2, 4));

        int[] arr2 = {10, 20, 30, 40, 50};
        System.out.println(printKClosest(arr2, 3, 25));
    }
}
