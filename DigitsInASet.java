import java.util.LinkedList;
import java.util.Queue;

class DigitsInASet {

    private static final int[] ALLOWED_DIGITS = {1, 2, 3, 4, 5};

    public static int countNumbers(int n) {
        if (n < 1) {
            return 0;
        }

        Queue<Long> queue = new LinkedList<>();
        int count = 0;

        for (int d : ALLOWED_DIGITS) {
            if (d <= n) {
                queue.offer((long) d);
                count++;
            }
        }

        while (!queue.isEmpty()) {
            long curr = queue.poll();
            for (int d : ALLOWED_DIGITS) {
                long next = curr * 10L + d;
                if (next <= n) {
                    queue.offer(next);
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(countNumbers(20));
        System.out.println(countNumbers(100));
    }
}
