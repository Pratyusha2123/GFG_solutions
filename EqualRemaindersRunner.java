public class EqualRemaindersRunner {

    private static long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    private static int countDivisors(long n) {
        int count = 0;
        for (long i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                count++;
                if (i != n / i) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int sameMod(int[] arr) {
        if (arr.length <= 1) {
            return -1;
        }

        long g = 0;
        for (int i = 1; i < arr.length; i++) {
            long diff = Math.abs((long) arr[i] - arr[0]);
            g = gcd(g, diff);
        }

        if (g == 0) {
            return -1;
        }

        return countDivisors(g);
    }

    public static void main(String[] args) {
        int[] sample1 = {38, 6, 34};
        int[] sample2 = {3, 2};

        System.out.println(sameMod(sample1)); // Output: 3
        System.out.println(sameMod(sample2)); // Output: 1
    }
}
