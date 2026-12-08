class LabRecord {
    
    private String name;
    private int attendence;
    private int labReport;
    private int labPerfromance;
    private int labFinal;
    static final int PASS_MARK=40;
    static final String DASHED_LINE="------------------------------";

    LabRecord(String name, int attendence, int labReport, int labPerfromance, int labFinal){
        this.name = name;
        this.attendence = attendence;
        this.labReport = labReport;
        this.labPerfromance = labPerfromance;
        this.labFinal = labFinal;
    }

    public int getTotal(){
        return attendence+labReport+labPerfromance+labFinal;
    }

    public String getGrade(){
        if(getTotal()>=80 && getTotal()<=100){
            return "A+";
        }
        if(getTotal()>=75 && getTotal()<=79){
            return "A";
        }
        if(getTotal()>=70 && getTotal()<=74){
            return "A-";
        }
        if(getTotal()>=65 && getTotal()<=69){
            return "B+";
        }
        if(getTotal()>=60 && getTotal()<=64){
            return "B";
        }
        if(getTotal()>=55 && getTotal()<=59){
            return "B-";
        }
        if(getTotal()>=50 && getTotal()<=54){
            return "C+";
        }
        if(getTotal()>=45 && getTotal()<=49){
            return "C";
        }
        if(getTotal()>=40 && getTotal()<=44){
            return "D";
        }
        if(getTotal()<40){
            return "F";
        }
        return "Invalid Total";
    }

    static void hasPassed(LabRecord[] arr){
        int passed=0;
        for(LabRecord lr : arr){
            if(!lr.getGrade().equals("F")){
                passed+=1;
            }
        }
        System.out.println("Passed: "+passed+" out of "+arr.length);
    }

    static void averageMarks(LabRecord[] arr){
        int total=0;
        for(LabRecord lr : arr){
            total+=lr.getTotal();
        }
        double average = total/arr.length;
        System.out.println("Class average: "+average);
    }

    static void topper(LabRecord[] arr){
        LabRecord topper = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i].getTotal()>topper.getTotal()){
                topper = arr[i];
            }
        }
        System.out.println("Top scorer: "+topper.name+ " ("+topper.getTotal()+" )");
    }

    static void markInfo(LabRecord[] arr){
        for(LabRecord lr : arr){
            System.out.println(lr.name+": "+lr.getTotal()+" ("+lr.getGrade()+")");
        }
    }

}

