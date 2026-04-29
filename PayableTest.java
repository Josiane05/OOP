import java.util.ArrayList;

public class PayableTest {
    public static void main(String[] args) {
        ArrayList<Payable> list = new ArrayList<Payable>();

        list.add(new Invoice("INV-001", "Laptop Stand", 3, 45.99));
        list.add(new Invoice("INV-002", "Wireless Mouse", 5, 25.50));
        list.add(new SalariedEmployee("Mary", "Jones", 1200.00));

        for (Payable item : list) {
            System.out.println(item);
            System.out.printf("Payment Amount: $%.2f%n%n", item.getPaymentAmount());
        }
    }
}