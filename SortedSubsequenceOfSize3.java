import java.util.ArrayList;
import java.util.List;

class SortedSubsequenceOfSize3 {

    public static List<Integer> find3Numbers(int[] arr) {
        List<Integer> result = new ArrayList<>();
        if (arr == null || arr.length < 3) {
            return result;
        }

        int n = arr.length;
        int[] smaller = new int[n];
        int minIdx = 0;
        smaller[0] = -1;

        for (int i = 1; i < n; i++) {
            if (arr[i] <= arr[minIdx]) {
                minIdx = i;
                smaller[i] = -1;
            } else {
                smaller[i] = minIdx;
            }
        }

        int[] greater = new int[n];
        int maxIdx = n - 1;
        greater[n - 1] = -1;

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] >= arr[maxIdx]) {
                maxIdx = i;
                greater[i] = -1;
            } else {
                greater[i] = maxIdx;
            }
        }

        for (int j = 0; j < n; j++) {
            if (smaller[j] != -1 && greater[j] != -1) {
                result.add(arr[smaller[j]]);
                result.add(arr[j]);
                result.add(arr[greater[j]]);
                return result;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {12, 11, 10, 5, 6, 2, 30};
        System.out.println(find3Numbers(arr1));

        int[] arr2 = {1, 1, 1};
        System.out.println(find3Numbers(arr2));
    }
}
