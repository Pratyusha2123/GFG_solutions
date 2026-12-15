import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class MissingIntervalsInArray {

    public static List<List<Integer>> missingRanges(int[] arr, int lower, int upper) {
        List<List<Integer>> result = new ArrayList<>();
        if (lower > upper) {
            return result;
        }

        long current = lower;
        long targetUpper = upper;

        if (arr != null) {
            for (int num : arr) {
                long val = num;
                if (val < current) {
                    continue;
                }
                if (val > targetUpper) {
                    break;
                }
                if (val > current) {
                    result.add(Arrays.asList((int) current, (int) (val - 1)));
                }
                current = val + 1;
            }
        }

        if (current <= targetUpper) {
            result.add(Arrays.asList((int) current, (int) targetUpper));
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {14, 15, 20, 30, 31, 45};
        System.out.println(missingRanges(arr1, 10, 50));

        int[] arr2 = {-48, -10, -6, -4, 0, 4, 17};
        System.out.println(missingRanges(arr2, -54, 17));

        int[] arr3 = {15, 16, 17, 18};
        System.out.println(missingRanges(arr3, 15, 18));
    }
}
