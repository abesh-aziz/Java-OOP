package Assignment;
// Abesh Aziz. 252-35-188
abstract class Employee {
    private String name;
    protected double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() { return name; }
    abstract double salary();
    void printId() { System.out.println("ID card: " + name); } //error 2. fix
}

class Teacher extends Employee {
    Teacher(String name) { //error 1. fix: called super constructor
        super(name, 50000);
    }
    double salary() { return baseSalary + 5000; } //error 3. fix made salary double default
    void printId() { System.out.println("Teacher ID card"); }
}

class Officer extends Employee {
    Officer(String name) { super(name, 40000); }
    double salary() { return baseSalary; }
    void approve() { System.out.println(getName() + " approved the file"); }
}

public class Office {
    public static void main(String[] args) {
        Employee e1 = new Teacher("Rafi"); //error 4: made rafi a teacher 
        Employee e2 = new Officer("Nusrat");
        System.out.println(e2.getName()); //error 5. used getter
        ((Officer)e2).approve(); //error 6. downcasted e2
        double total = e2.salary(); //error 7. changed int to double
        Employee e3 = new Officer("Karim"); //error 8. changed teacher to officer
        Officer o = (Officer) e3; 
        o.approve();
        System.out.println("Abesh Aziz. 252-35-188");
    }
}