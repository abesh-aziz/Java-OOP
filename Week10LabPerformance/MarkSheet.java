package Week10LabPerformance;

public public class MarkSheet {
    public static void main(String[] args) {
        String[] n = {"Shanto", "Pial", "Abesh", "Sabbir", "Tamal"};
        int[] m1 = {9, 8, 10, 4, 7};
        int[] m2 = {22, 18, 20, 10, 15};
        int[] m3 = {23, 19, 21, 11, 17};
        int[] m4 = {32, 27, 25, 12, 24};

        System.out.println("------------------------------");
        System.out.println("SE 217 Lab Mark Sheet");
        System.out.println("------------------------------");
        for (int i = 0; i < n.length; i++) {
            int t = m1[i] + m2[i] + m3[i] + m4[i];
            String g;
            if (t >= 40) {
                if (t >= 80) {
                    g = "A+";
                } else if (t >= 75) {
                    g = "A";
                } else if (t >= 70) {
                    g = "A-";
                } else if (t >= 65) {
                    g = "B+";
                } else if (t >= 60) {
                    g = "B";
                } else if (t >= 55) {
                    g = "B-";
                } else if (t >= 50) {
                    g = "C+";
                } else if (t >= 45) {
                    g = "C";
                } else {
                    g = "D";
                }
            } else {
                g = "F";
            }
            System.out.println(n[i] + ": " + t + " (" + g + ")");
        }
        System.out.println("------------------------------");
        int s = 0;
        int p = 0;
        int h = 0;
        String hn = "";
        for (int i = 0; i < n.length; i++) {
            int t = m1[i] + m2[i] + m3[i] + m4[i];
            s = s + t;
            if (t >= 40) {
                p++;
            }
            if (t > h) {
                h = t;
                hn = n[i];
            }
        }
        System.out.println("Class average: " + (double) s / n.length);
        System.out.println("Passed: " + p + " of " + n.length);
        System.out.println("Top scorer: " + hn + " (" + h + ")");
        System.out.println("------------------------------");
    }
} {
    
}
