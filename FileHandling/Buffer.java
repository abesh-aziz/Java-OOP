package FileHandling;
import java.io.*;
public class Buffer {
    public static void main(String[] args) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("future.txt", true));
        String[] arr = {"Disappointment", "Regret", "Exestential Crisis"};
        for(String s: arr){
            bw.write(s);
            bw.write("\n");
        }
        bw.close();

        BufferedReader br = new BufferedReader(new FileReader("future.txt"));
        String line;
        while((line=br.readLine())!=null){
            System.out.println(line.toUpperCase());
        }
        br.close();
    }
}
