class PythagoreanTriplet {
    public static boolean pythagoreanTriplet(int[] arr) {
        if (arr == null || arr.length < 3) {
            return false;
        }

        int maxVal = 0;
        for (int val : arr) {
            if (val > maxVal) {
                maxVal = val;
            }
        }
        if (maxVal == 0) {
            return false;
        }

        int[] freq = new int[maxVal + 1];
        for (int val : arr) {
            freq[val]++;
        }

        for (int a = 1; a <= maxVal; a++) {
            if (freq[a] == 0) {
                continue;
            }

            for (int b = a; b <= maxVal; b++) {
                if (freq[b] == 0) {
                    continue;
                }
                if (a == b && freq[a] < 2) {
                    continue;
                }

                long sumSq = (long) a * a + (long) b * b;
                int c = (int) Math.sqrt(sumSq);

                if (c <= maxVal && (long) c * c == sumSq && freq[c] > 0) {
                    if (c == a || c == b) {
                        int needed = (a == b) ? 3 : 2;
                        if (freq[c] < needed) {
                            continue;
                        }
                    }
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 2, 4, 6, 5};
        System.out.println(pythagoreanTriplet(arr1)); 

        int[] arr2 = {3, 8, 5};
        System.out.println(pythagoreanTriplet(arr2));

        int[] arr3 = {1, 1, 1};
        System.out.println(pythagoreanTriplet(arr3)); 
    }
}
