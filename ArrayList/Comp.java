package ArrayList;
import java.util.*;

public class Comp {
    public static void main(String[] args) {
        ArrayList<Integer> misery = new ArrayList<>(List.of(8, 12, 1, 17, 33));
        ArrayList<Integer> company = new ArrayList<>(List.of(1, 7, 2, 9, 6));

        misery.addAll(company);
        System.out.println("Added all: "+misery);

        System.out.println("Contains?: "+company.contains(misery)); //contains everything
    }
}
