package workshop2;

class BaseVehicle {
    void start() {
        System.out.println("Vehicle starting...");
    }
}

class SportsCar extends BaseVehicle {
    @Override
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class q6 {
    public static void main(String[] args) {
        SportsCar car = new SportsCar();
        car.start();
    }
}