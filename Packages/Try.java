package Packages;
import PackageDump.Demo;
import PackageDump.Sub.SubDemo;
public class Try {
    public static void main(String[] args) {
        Demo d = new Demo("Soul", 001);
        System.out.println("Name: "+d.getName());
        System.out.println("ID: "+d.getId());
        SubDemo s = new SubDemo(true);
        SubDemo v = new SubDemo(false);
        s.result();
        v.result();
    }
}
