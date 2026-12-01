import java.util.ArrayList;
import java.util.Arrays;

class OverlappingIntervals {
    public static ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return result;
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        ArrayList<Integer> current = new ArrayList<>(2);
        current.add(arr[0][0]);
        current.add(arr[0][1]);
        result.add(current);

        for (int i = 1; i < arr.length; i++) {
            int start = arr[i][0];
            int end = arr[i][1];

            ArrayList<Integer> last = result.get(result.size() - 1);
            if (start <= last.get(1)) {
                last.set(1, Math.max(last.get(1), end));
            } else {
                ArrayList<Integer> next = new ArrayList<>(2);
                next.add(start);
                next.add(end);
                result.add(next);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] arr1 = {{1, 3}, {2, 4}, {6, 8}, {9, 10}};
        System.out.println(mergeOverlap(arr1)); 

        int[][] arr2 = {{6, 8}, {1, 9}, {2, 4}, {4, 7}};
        System.out.println(mergeOverlap(arr2)); 
    }
}
