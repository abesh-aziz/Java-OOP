package ArrayList;
import java.util.ArrayList;

public class Basic {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList();

        list.add(12);
        list.add(21);
        list.add(11);
        list.add(7);
        list.add(560);

        System.out.println(list.size());

        System.out.println(list);
        
        list.remove(1); //insert index to remove

        System.out.println(list.size());//not .length()
        System.out.println(list);

        list.add(2, 18); //index, data. right shifts
        System.out.println(list);
        
        System.out.println(list.get(0)); //index
        }
}
