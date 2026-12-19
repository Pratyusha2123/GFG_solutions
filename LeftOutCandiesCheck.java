public class LeftOutCandiesCheck {

    public static int leftCandies(int n, int m) {
        long roundSum = (long) n * (n + 1) / 2;
        long remaining = m % roundSum;

        int need = 1;
        while (remaining >= need) {
            remaining -= need;
            need++;
        }

        return (int) remaining;
    }

    public static void main(String[] args) {
        System.out.println(leftCandies(4, 11)); // Output: 0
        System.out.println(leftCandies(4, 12)); // Output: 1
    }
}