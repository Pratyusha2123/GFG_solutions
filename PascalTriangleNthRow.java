import java.util.ArrayList;

class PascalTriangleNthRow {
    public static ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        ArrayList<Integer> row = new ArrayList<>();
        if (n <= 0) {
            return row;
        }

        long val = 1L;
        row.add((int) val);

        for (int i = 1; i < n; i++) {
            val = val * (n - i) / i;
            row.add((int) val);
        }

        return row;
    }

    public static void main(String[] args) {
        System.out.println(nthRowOfPascalTriangle(4)); 
        System.out.println(nthRowOfPascalTriangle(1)); 
        System.out.println(nthRowOfPascalTriangle(5)); 
    }
}
