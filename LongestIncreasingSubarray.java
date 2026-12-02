import java.util.ArrayList;

class LongestIncreasingSubarray {
    public static ArrayList<Integer> longIncSubArr(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return result;
        }

        int n = arr.length;
        int currStart = 0;
        int bestStart = 0;
        int bestLen = 1;

        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i - 1]) {
                int currLen = i - currStart + 1;
                if (currLen > bestLen) {
                    bestLen = currLen;
                    bestStart = currStart;
                }
            } else {
                currStart = i;
            }
        }

        result = new ArrayList<>(bestLen);
        for (int i = bestStart; i < bestStart + bestLen; i++) {
            result.add(arr[i]);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {5, 6, 3, 5, 7, 8, 9, 1, 2};
        System.out.println(longIncSubArr(arr1)); 

        int[] arr2 = {12, 13, 1, 5, 4, 7, 8, 10, 10, 11};
        System.out.println(longIncSubArr(arr2)); 
    }
}
