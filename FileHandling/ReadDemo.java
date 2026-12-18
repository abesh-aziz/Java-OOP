package FileHandling;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class ReadDemo {
    public static void main(String[] args) {
        try{
            Scanner reader = new Scanner(new File("notes.txt"));
            int lineNo=1;
            while(reader.hasNextLine()){
                String line = reader.nextLine();//not needed can just print reader.nextline
                System.out.println("Line: "+lineNo+" "+line);
                lineNo++;
            }
            reader.close();
        }
        catch(FileNotFoundException e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}
