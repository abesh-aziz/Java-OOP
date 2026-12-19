package PackageDump.Sub;

public class SubDemo {
    private boolean success;
    public SubDemo(boolean success){
        this.success=success;
    }
    public void result(){
        if(success){
            System.out.println("Succeeded Using SubPackages");
        }
        else{
            System.out.println("Failed to Use SubPackages");
        }
    }
}
