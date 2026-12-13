package workshop2;

interface Flyable {
    void fly();
}

class Bird implements Flyable {
    @Override
    public void fly() {
        System.out.println("Bird is flying.");
    }
}

class WildAnimal {
    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Eagle extends WildAnimal implements Flyable {
    @Override
    public void fly() {
        System.out.println("Eagle soars high.");
    }
}

public class q4 {
    public static void main(String[] args) {
        Eagle eagle = new Eagle();
        eagle.eat();
        eagle.fly();
    }
}