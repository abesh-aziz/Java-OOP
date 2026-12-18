package ArrayList;
import java.util.ArrayList;
import java.util.List;

public class Arraying {
    public static void main(String[] args) { 
        ArrayList<Integer> arr = new ArrayList<>(List.of(11, 24, 7, 5, 3, 89));
        arr.set(3, 17); //index, value
        System.out.println(arr);

        arr.remove(Integer.valueOf(3));

        System.out.println(arr.contains(17));//contains check
        System.out.println(arr);

        arr.clear();//delete the list
        System.out.println(arr);
        
    }
}
