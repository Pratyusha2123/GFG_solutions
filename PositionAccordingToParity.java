import java.util.ArrayList;

class PositionAccordingToParity {

    public static ArrayList<Integer> arrangeOddAndEven(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return result;
        }

        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();

        for (int num : arr) {
            if (num % 2 == 0) {
                even.add(num);
            } else {
                odd.add(num);
            }
        }

        result = new ArrayList<>(arr.length);
        int eIdx = 0;
        int oIdx = 0;
        boolean placeEven = true;

        while (eIdx < even.size() && oIdx < odd.size()) {
            if (placeEven) {
                result.add(even.get(eIdx++));
            } else {
                result.add(odd.get(oIdx++));
            }
            placeEven = !placeEven;
        }

        while (eIdx < even.size()) {
            result.add(even.get(eIdx++));
        }

        while (oIdx < odd.size()) {
            result.add(odd.get(oIdx++));
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 6}; 
        System.out.println(arrangeOddAndEven(arr1)); 

        int[] arr2 = {3, 7, 4, 1};
        System.out.println(arrangeOddAndEven(arr2)); 
    }
}

