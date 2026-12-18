package ArrayList;
import java.util.*;

public class Final {
    public static void main(String[] args) {
        ArrayList<Integer> sleep = new ArrayList<>(List.of(22, 13, 67, 43, 68));
        Collections.rotate(sleep, 2);
        System.out.println("Rotated last: "+sleep);
        Collections.rotate(sleep, -2);
        System.out.println("Rotated first: "+sleep);

        sleep.removeIf(x -> x<20); //lambda expression
        System.out.println("After removal: "+sleep);

        sleep.removeIf(x->x%2==0); //remove even numbers
        System.out.println("Only oddballs left: "+sleep);

        sleep.replaceAll(x->x+2); //conditional replacement
        System.out.println("After replacement: "+sleep);

        sleep.forEach(x->System.out.print(x+"    "));//print via foreach
    }
}
