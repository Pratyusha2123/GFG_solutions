import java.util.ArrayList;
import java.util.Collections;

class JavaArrayListOperation {
    public static void insert(ArrayList<Character> clist, char c) {
        if (clist == null) {
            return;
        }
        clist.add(c);
    }
    public static void freq(ArrayList<Character> clist, char c) {
        if (clist == null || !clist.contains(c)) {
            System.out.println(-1);
            return;
        }
        System.out.println(Collections.frequency(clist, c));
    }

    public static void main(String[] args) {
        ArrayList<Character> list1 = new ArrayList<>();
        insert(list1, 'g');
        insert(list1, 'e');
        insert(list1, 'e');
        insert(list1, 'k');
        insert(list1, 's');
        freq(list1, 'e'); 
        ArrayList<Character> list2 = new ArrayList<>();
        insert(list2, 'c');
        insert(list2, 'p');
        insert(list2, 'p');
        freq(list2, 'f'); 
    }
}
