public class EmployeeTest {
    public static void main(String[] args) {
        Employee emp = new Employee("John", "Doe", "123-45-6789");
        System.out.println("--- Employee ---");
        System.out.println(emp);

        CommissionEmployee ce = new CommissionEmployee(
            "Jane", "Smith", "987-65-4321", 10000, 0.06);
        System.out.println("\n--- Commission Employee ---");
        System.out.println(ce);

        BasePlusCommissionEmployee bpce = new BasePlusCommissionEmployee(
            "Tom", "Brown", "111-22-3333", 8000, 0.05, 500);
        System.out.println("\n--- Base Plus Commission Employee ---");
        System.out.println(bpce);
    }
}