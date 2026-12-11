package FileHandling;
import java.io.File;
import java.io.IOException;

public class FileDemo {
    public static void main(String[] args) {
        File f = new File("notes.txt");
        
        try{
            if(f.createNewFile()){
                System.out.println("Created File: "+f.getName());
            }
            else{
                System.out.println("File already exists");
            }
            System.out.println("Path: "+f.getAbsolutePath());
            System.out.println("Lenght: "+f.length()+" bytes");
        }
        catch(IOException e){
            System.out.println("Error "+e.getMessage());
        }
    }
}
