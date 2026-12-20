package Workshop3;

final class ImmutableName {
    private final String firstName;
    private final String lastName;

    public ImmutableName(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    @Override
    public String toString() { return firstName + " " + lastName; }
}

public class q3 {
    public static void main(String[] args) {
        ImmutableName name = new ImmutableName("Lionel", "Messi");
        System.out.println("Immutable Name: " + name);
        // name.firstName = "Pedri"; // Compilation error: final field cannot be modified
    }
}