package Week6LabPerformance;
//252-35-188. Abesh Aziz
class Employee{
    public void work(){
        System.out.println("Employee is working");
    }

}

class Manager extends Employee{
    @Override
    public void work(){
        System.out.println("Manager is working");
    }
}

class Developer extends Employee{
    @Override
    public void work(){
        System.out.println("Developer is writing code");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Abesh Aziz. 252-35-188");
        Employee e = new Manager();
        e.work();
    }
}
