package FileHandling;
import java.io.File;
import java.io.IOException;

public class FolderDemo {
    public static void main(String[] args) {
        File dir = new File("reports");
        dir.mkdir(); //creating folder
        try{
            new File(dir, "nov.txt").createNewFile();
            new File(dir, "dec.txt").createNewFile();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        for(String name: dir.list()){
            System.out.println("-"+name);
        }
        File f = new File(dir, "nov.txt");
        System.out.println("Deleted? "+f.delete());
        System.out.println("Files left: "+dir.list().length);
    }
}
