import java.util.ArrayList;
import java.util.Arrays;

class SumOf2Primes {

    public static ArrayList<Integer> getPrimes(int n) {
        ArrayList<Integer> result = new ArrayList<>();
        if (n < 4) {
            result.add(-1);
            result.add(-1);
            return result;
        }

        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; (long) i * i <= n; i++) {
            if (isPrime[i]) {
                for (long j = (long) i * i; j <= n; j += i) {
                    isPrime[(int) j] = false;
                }
            }
        }

        for (int a = 2; a <= n / 2; a++) {
            int b = n - a;
            if (isPrime[a] && isPrime[b]) {
                result.add(a);
                result.add(b);
                return result;
            }
        }

        result.add(-1);
        result.add(-1);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(getPrimes(10));
        System.out.println(getPrimes(3));
    }
}
