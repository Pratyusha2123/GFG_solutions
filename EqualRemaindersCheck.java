public class EqualRemaindersCheck {

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static int sameMod(int[] arr) {
        int n = arr.length;
        int g = 0;

        for (int i = 1; i < n; i++) {
            int diff = Math.abs(arr[i] - arr[i - 1]);
            g = gcd(g, diff);
        }

        if (g == 0) {
            return -1;
        }

        int divisorCount = 0;
        for (int d = 1; (long) d * d <= g; d++) {
            if (g % d == 0) {
                divisorCount++;
                if (d != g / d) {
                    divisorCount++;
                }
            }
        }

        return divisorCount;
    }

    public static void main(String[] args) {
        int[] sample1 = {38, 6, 34};
        int[] sample2 = {3, 2};

        System.out.println(sameMod(sample1)); // Output: 3
        System.out.println(sameMod(sample2)); // Output: 1
    }
}
