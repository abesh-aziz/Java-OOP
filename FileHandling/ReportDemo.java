package FileHandling;
import java.io.*;
public class ReportDemo {
    public static void main(String[] args) throws IOException{
        PrintWriter pw = new PrintWriter(new FileWriter("reports.txt", true));
        pw.println("ID Name CGPA");
        pw.printf("%-6d%-9s%.2f\n", 101, "Rahim", 3.9765);
        pw.printf("%-6d%-9s%.2f\n", 102, "Karim", 3.8897);
        pw.close();

        BufferedReader br = new BufferedReader(new FileReader("reports.txt"));
        String exists;
        while((exists=br.readLine())!=null){
            System.out.println(exists);
        }
        br.close();
    }
}
