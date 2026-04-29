public class SalariedEmployee extends PayableEmployee {
    private double weeklySalary;

    public SalariedEmployee(String firstName, String lastName, double weeklySalary) {
        super(firstName, lastName);
        this.weeklySalary = weeklySalary;
    }

    public double getPaymentAmount() {
        return weeklySalary;
    }

    public String toString() {
        return "Salaried Employee | Name: " + super.toString() +
               " | Weekly Salary: $" + weeklySalary;
    }
}