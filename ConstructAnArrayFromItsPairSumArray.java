import java.util.ArrayList;

class ConstructAnArrayFromItsPairSumArray {

    public static ArrayList<Integer> constructArr(int[] arr) {
        ArrayList<Integer> res = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return res;
        }

        int m = arr.length;
        if (m == 1) {
            res.add(0);
            res.add(arr[0]);
            return res;
        }

        // Pair-sum order:
        // arr[0]     = r0 + r1
        // arr[1]     = r0 + r2
        // arr[n - 1] = r1 + r2
        long s01 = arr[0];
        long s02 = arr[1];
        long s12 = arr[m - 1];

        long r0 = (s01 + s02 - s12) / 2L;
        long r1 = s01 - r0;
        long r2 = s02 - r0;

        res.add((int) r0);
        res.add((int) r1);
        res.add((int) r2);

        // For k >= 3, pair (0, k) appears at index k - 1 in row-major upper triangle
        int n = (int) ((1.0 + Math.sqrt(1.0 + 8.0 * m)) / 2.0);
        for (int k = 3; k < n; k++) {
            long rk = (long) arr[k - 1] - r0;
            res.add((int) rk);
        }

        return res;
    }

    public static void main(String[] args) {
        int[] arr1 = {4, 5, 3};
        System.out.println(constructArr(arr1));

        int[] arr2 = {3};
        System.out.println(constructArr(arr2));
    }
}