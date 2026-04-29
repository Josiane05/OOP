public class BasePlusCommissionEmployee extends CommissionEmployee {
    private double baseSalary;

    public BasePlusCommissionEmployee(String firstName, String lastName,
            String socialSecurityNumber, double grossSales,
            double commissionRate, double baseSalary) {
        super(firstName, lastName, socialSecurityNumber, grossSales, commissionRate);
        this.baseSalary = baseSalary;
    }

    public double earnings() {
        return super.earnings() + baseSalary;
    }

    public String toString() {
        return super.toString() + " | Base Salary: " + baseSalary +
               " | Total Earnings: " + earnings();
    }
}