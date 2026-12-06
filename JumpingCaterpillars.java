import java.util.HashSet;
import java.util.Set;

class JumpingCaterpillars {
    public static int uneatenLeaves(int[] arr, int m) {
        if (m <= 0) {
            return 0;
        }
        if (arr == null || arr.length == 0) {
            return m;
        }

        boolean[] eaten = new boolean[m + 1];
        Set<Integer> seen = new HashSet<>();

        for (int k : arr) {
            if (k <= 0) {
                continue;
            }
            if (k == 1) {
                return 0;
            }
            if (!seen.add(k)) {
                continue;
            }
            for (long leaf = 1L; leaf <= m; leaf += k) {
                eaten[(int) leaf] = true;
            }
        }

        int uneatenCount = 0;
        for (int leaf = 1; leaf <= m; leaf++) {
            if (!eaten[leaf]) {
                uneatenCount++;
            }
        }

        return uneatenCount;
    }

    public static void main(String[] args) {
        int[] arr1 = {2, 3, 5};
        System.out.println(uneatenLeaves(arr1, 10)); 

        int[] arr2 = {1, 4};
        System.out.println(uneatenLeaves(arr2, 5));  
    }
}
