class MaxProductSubset {

    private static final long MOD = 1_000_000_007L;

    public static int findMaxProduct(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int n = arr.length;
        if (n == 1) {
            return (int) (((arr[0] % MOD) + MOD) % MOD);
        }

        int negCount = 0;
        int zeroCount = 0;
        int posCount = 0;
        int maxNeg = Integer.MIN_VALUE;
        long prod = 1L;

        for (int x : arr) {
            if (x == 0) {
                zeroCount++;
                continue;
            }
            if (x < 0) {
                negCount++;
                if (x > maxNeg) {
                    maxNeg = x;
                }
            } else {
                posCount++;
            }
            prod = (prod * (((x % MOD) + MOD) % MOD)) % MOD;
        }

        if (posCount == 0) {
            if (negCount == 0) {
                return 0;
            }
            if (negCount == 1) {
                return zeroCount > 0 ? 0 : (int) (((maxNeg % MOD) + MOD) % MOD);
            }
        }

        if (negCount % 2 != 0) {
            long invMaxNeg = modInverse(((maxNeg % MOD) + MOD) % MOD, MOD);
            prod = (prod * invMaxNeg) % MOD;
        }

        return (int) prod;
    }

    private static long modInverse(long a, long mod) {
        return modPow(a, mod - 2, mod);
    }

    private static long modPow(long base, long exp, long mod) {
        long result = 1L;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1L;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {-1, 0, -2, 4, 3};
        System.out.println(findMaxProduct(arr1));

        int[] arr2 = {-1, 0};
        System.out.println(findMaxProduct(arr2));

        int[] arr3 = {5};
        System.out.println(findMaxProduct(arr3));
    }
}
