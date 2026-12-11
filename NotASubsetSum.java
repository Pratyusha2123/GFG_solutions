import java.util.Arrays;

class NotASubsetSum {

    public static int findSmallest(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 1;
        }

        Arrays.sort(arr);

        long res = 1L;
        for (int num : arr) {
            if (num > res) {
                break;
            }
            res += num;
        }

        return (int) res;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 1, 2};
        System.out.println(findSmallest(arr1));

        int[] arr2 = {3, 10, 9, 6, 20, 28};
        System.out.println(findSmallest(arr2));
    }
}
