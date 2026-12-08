import java.util.HashSet;
import java.util.Set;

class ProductPair {

    public static boolean isProduct(int[] arr, long target) {
        if (arr == null || arr.length < 2) {
            return false;
        }

        Set<Long> seen = new HashSet<>();

        for (int num : arr) {
            long x = (long) num;

            if (target == 0) {
                if (x == 0) {
                    return true;
                }
                seen.add(x);
                continue;
            }

            if (x != 0 && target % x == 0) {
                long needed = target / x;
                if (seen.contains(needed)) {
                    return true;
                }
            }

            seen.add(x);
        }

        return false;
    }

    public static void main(String[] args) {
        int[] arr1 = {10, 20, 9, 40};
        System.out.println(isProduct(arr1, 400L));

        int[] arr2 = {-10, 20, 9, -40};
        System.out.println(isProduct(arr2, 30L));

        int[] arr3 = {-10, 0, 9, -40};
        System.out.println(isProduct(arr3, 0L));
    }
}
