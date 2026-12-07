class RightmostNonZeroDigit {
    public static int rightmostNonZeroDigit(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int c2 = 0;
        int c5 = 0;

        for (int x : arr) {
            if (x == 0) {
                return -1;
            }
            int num = x;
            while (num % 2 == 0) {
                c2++;
                num /= 2;
            }
            while (num % 5 == 0) {
                c5++;
                num /= 5;
            }
        }

        int trailingZeros = Math.min(c2, c5);
        int rem2 = c2 - trailingZeros;
        int rem5 = c5 - trailingZeros;

        long ans = 1L;
        for (int x : arr) {
            int num = x;
            while (num % 2 == 0) {
                num /= 2;
            }
            while (num % 5 == 0) {
                num /= 5;
            }
            ans = (ans * (num % 10)) % 10;
        }

        for (int i = 0; i < rem2; i++) {
            ans = (ans * 2) % 10;
        }

        for (int i = 0; i < rem5; i++) {
            ans = (ans * 5) % 10;
        }

        return (int) ans;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 23, 30, 45};
        System.out.println(rightmostNonZeroDigit(arr1)); 

        int[] arr2 = {1, 2, 3, 4, 5};
        System.out.println(rightmostNonZeroDigit(arr2)); 
    }
}

