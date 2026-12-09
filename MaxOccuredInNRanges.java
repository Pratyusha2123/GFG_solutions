import java.util.Arrays;
import java.util.List;

class MaxOccuredInNRanges {

    public static int maxOccured(List<Integer> L, List<Integer> R) {
        if (L == null || R == null || L.isEmpty() || R.isEmpty()) {
            return -1;
        }

        int n = L.size();
        int maxR = 0;
        for (int r : R) {
            if (r > maxR) {
                maxR = r;
            }
        }

        int[] diff = new int[maxR + 2];

        for (int i = 0; i < n; i++) {
            int start = L.get(i);
            int end = R.get(i);
            diff[start] += 1;
            diff[end + 1] -= 1;
        }

        int maxCount = diff[0];
        int ans = 0;

        for (int x = 1; x <= maxR; x++) {
            diff[x] += diff[x - 1];
            if (diff[x] > maxCount) {
                maxCount = diff[x];
                ans = x;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        List<Integer> L1 = Arrays.asList(1, 4, 3, 1);
        List<Integer> R1 = Arrays.asList(15, 8, 5, 4);
        System.out.println(maxOccured(L1, R1));

        List<Integer> L2 = Arrays.asList(1, 5, 9, 13, 21);
        List<Integer> R2 = Arrays.asList(15, 8, 12, 20, 30);
        System.out.println(maxOccured(L2, R2));
    }
}
