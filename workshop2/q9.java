package workshop2;

interface RunnableTask {
    void run();
}

class RaceCar implements RunnableTask {
    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}

public class q9 {
    public static void main(String[] args) {
        RaceCar car = new RaceCar();
        car.run();
    }
}