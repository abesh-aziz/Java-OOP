package Assignment;

class Device {
    protected String brand;
    static int count = 0;

    Device() {
        this("Generic");
        System.out.println("Device()");
    }

    Device(String brand) {
        this.brand = brand;
        count++;
        System.out.println("Device(" + brand + ")");
    }

    void powerOn() {
        System.out.println(brand + " is starting");
    }
}

class Phone extends Device {
    private int battery;

    Phone(int battery) {
        super();
        this.battery = battery;
        System.out.println("Phone with " + battery + "%");
    }

    Phone(String brand, int battery) {
        super(brand);
        this.battery = battery;
    }

    @Override
    void powerOn() {
        if (battery < 20) {
            System.out.println(brand + " says: charge me first!");
        } else {
            super.powerOn();
            System.out.println("Home screen ready");
        }
    }
}

public class TraceOne {
    public static void main(String[] args) {
        Device d1 = new Phone(15);
        Device d2 = new Phone("Nova", 80);
        Device d3 = new Device("Orbit");

        d1.powerOn();
        d2.powerOn();
        d3.powerOn();
        System.out.println("Total devices: " + Device.count);
    }
} 
