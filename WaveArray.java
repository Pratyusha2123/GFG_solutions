import java.util.Arrays;

class WaveArray {
    public static void sortInWave(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i += 2) {
            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        sortInWave(arr1);
        System.out.println(Arrays.toString(arr1)); 

        int[] arr2 = {2, 4, 7, 8, 9, 10};
        sortInWave(arr2);
        System.out.println(Arrays.toString(arr2)); 
        int[] arr3 = {1};
        sortInWave(arr3);
        System.out.println(Arrays.toString(arr3)); 
    }
}
