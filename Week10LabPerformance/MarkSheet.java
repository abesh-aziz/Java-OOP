//252-35-188. Abesh Aziz
public class MarkSheet {
    public static void main(String[] args) {
        System.out.println("Abesh Aziz. 252-35-188");
        System.out.println(LabRecord.DASHED_LINE);
        System.out.println("SE 217 Lab Mark Sheet");
        System.out.println(LabRecord.DASHED_LINE);

        LabRecord[] arr ={
            new LabRecord("Shanto", 9, 22, 23, 32),
            new LabRecord("Pial", 8, 18, 19, 27),
            new LabRecord("Abesh", 10, 20, 21, 25),
            new LabRecord("Sabbir", 4, 10, 11, 12),
            new LabRecord("Tamal", 7, 15, 17, 24)
        };

        LabRecord.markInfo(arr);
        System.out.println(LabRecord.DASHED_LINE);
        LabRecord.averageMarks(arr);
        LabRecord.hasPassed(arr);
        LabRecord.topper(arr);
        System.out.println(LabRecord.DASHED_LINE);
    }
}