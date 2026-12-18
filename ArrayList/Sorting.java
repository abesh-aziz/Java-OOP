package ArrayList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sorting {
    public static void main(String[] args) {
        ArrayList<Integer> sort = new ArrayList<>(List.of(4, 6, 3, 7, 1));
        sort.add(1);
        sort.add(1);

        System.out.println(sort.indexOf(1)); //first index
        System.out.println(sort.lastIndexOf(1));

        System.out.println(sort);
        System.out.println(Collections.max(sort));//get max

        System.out.println(Collections.min(sort));//get min

        Collections.sort(sort); //sort ascending
        System.out.println(sort);
    }
}
