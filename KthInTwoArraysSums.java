import java.util.Set;
import java.util.TreeSet;

class KthInTwoArraysSums {
    public static int kthItem(int[] a, int[] b, int k) {
        if (a == null || b == null || a.length == 0 || b.length == 0 || k <= 0) {
            return -1;
        }

        Set<Integer> distinctSums = new TreeSet<>();
        for (int x : a) {
            for (int y : b) {
                distinctSums.add(x + y);
            }
        }

        if (distinctSums.size() < k) {
            return -1;
        }

        int index = 1;
        for (int sum : distinctSums) {
            if (index == k) {
                return sum;
            }
            index++;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2};
        int[] b1 = {3, 4};
        System.out.println(kthItem(a1, b1, 3));

        int[] a2 = {1, 3, 4, 8, 10};
        int[] b2 = {20, 22, 30, 40};
        System.out.println(kthItem(a2, b2, 4)); 
    }
}
