package Packages;
import PackageDump.Demo;
public class Try {
    public static void main(String[] args) {
        Demo d = new Demo("Soul", 001);
        System.out.println("Name: "+d.getName());
        System.out.println("ID: "+d.getId());
    }
}
