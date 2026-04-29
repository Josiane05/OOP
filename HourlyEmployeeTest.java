public class HourlyEmployeeTest {
    public static void main(String[] args) {

        HourlyEmployee emp = new HourlyEmployee("Alice", "Johnson", "555-66-7777", 15.0, 45);
        System.out.println("--- Hourly Employee ---");
        System.out.println(emp);
        System.out.println("Earnings: $" + emp.earnings());

        System.out.println("\n--- Testing invalid hours (200) ---");
        try {
            emp.setHours(200);
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
    }
}
// c) — what happens if you set hours to 200:

//The setHours() method checks if the value is outside 0–168. Since 200 > 168, it throws an IllegalArgumentException with the message "Hours must be between 0 and 168." The program doesn't crash because we catch it in a try-catch block.