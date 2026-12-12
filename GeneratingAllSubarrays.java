import java.util.ArrayList;
import java.util.List;

class GeneratingAllSubarrays {

    public static List<List<Integer>> getSubArrays(int[] arr) {
        List<List<Integer>> result = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return result;
        }

        int n = arr.length;
        for (int start = 0; start < n; start++) {
            List<Integer> current = new ArrayList<>(n - start);
            for (int end = start; end < n; end++) {
                current.add(arr[end]);
                result.add(new ArrayList<>(current));
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        System.out.println(getSubArrays(arr1));

        int[] arr2 = {1, 2};
        System.out.println(getSubArrays(arr2));
    }
}
