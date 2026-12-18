package ArrayList;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class LastList {
    public static void main(String[] args) {
        ArrayList<Integer> listing = new ArrayList<>(List.of(37, 11, 2, 2, 2, 23, 18));
        System.out.println("Default: "+listing);

        Collections.swap(listing, 0,6); //swap indexes
        System.out.println("Swapped: "+listing);

        Collections.reverse(listing);//revers ethe arraylist
        System.out.println("Reversed: "+listing);
        
        Collections.sort(listing, Collections.reverseOrder()); //sort descending
        System.out.println("Sorted Descending: " +listing);

        int count = Collections.frequency(listing, 2);//frequency counting
        System.out.println("Frequency: "+count);

        Collections.shuffle(listing); //shuffling the list
        System.out.println("Shuffled: "+listing);
    }
}
