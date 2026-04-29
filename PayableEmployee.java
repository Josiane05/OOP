public abstract class PayableEmployee implements Payable {
    private String firstName;
    private String lastName;

    public PayableEmployee(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    public String toString() {
        return firstName + " " + lastName;
    }
}