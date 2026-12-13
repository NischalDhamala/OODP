package workshop2;

abstract class Appliance {
    void turnOn() {
        System.out.println("Appliance is turned ON.");
    }

    abstract void operate();
}

class WashingMachine extends Appliance {
    @Override
    void operate() {
        System.out.println("WashingMachine is washing clothes.");
    }
}

public class q8 {
    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine();
        wm.turnOn();
        wm.operate();
    }
}