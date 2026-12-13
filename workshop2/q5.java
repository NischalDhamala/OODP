package workshop2;

class ParentAnimal {
	ParentAnimal () {
		System.out.println("animal created");
		
	}
}
class puppy extends ParentAnimal {
	puppy() {
		super();
		System.out.println("dog created");
	}
}
public class q5 {
	public static void main(String[] args) {
		puppy dog = new puppy();
	}
}
