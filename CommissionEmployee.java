public class CommissionEmployee extends Employee {
    private double grossSales;
    private double commissionRate;

    public CommissionEmployee(String firstName, String lastName,
            String socialSecurityNumber, double grossSales, double commissionRate) {
        super(firstName, lastName, socialSecurityNumber);
        this.grossSales = grossSales;
        this.commissionRate = commissionRate;
    }

    public double earnings() {
        return grossSales * commissionRate;
    }

    public String toString() {
        return super.toString() + "\nGross Sales: " + grossSales +
               " | Commission Rate: " + commissionRate +
               " | Earnings: " + earnings();
    }
}