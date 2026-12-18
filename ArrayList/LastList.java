package ArrayList;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class LastList {
    public static void main(String[] args) {
        ArrayList<Integer> listing = new ArrayList<>(List.of(37, 11, 2, 23, 18));
        Collections.reverse(listing);
        System.out.println(listing);
    }
}
