package FileHandling;
import java.io.IOException;
import java.io.FileWriter;
public class WriteDemo {
    public static void main(String[] args) {
        try{
            FileWriter ov = new FileWriter("notes.txt");//override mode
            ov.write("Unemployment is destiny\n");
            ov.write("Being jobless after studying your whole life is amazing\n");
            ov.close();//else data won't be saved

            FileWriter ap = new FileWriter("notes.txt", true);//giving permission to append instead of overwrite
            ap.write("Fun earning 15,000 after getting a degree for 9,00,000\n");
            ap.close(); //saving to memeory
        }
        catch(IOException e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}
