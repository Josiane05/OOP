public class ProcessInput {

    public static void processInput(String number, int[] array, int index) {
        try {
            int parsed = Integer.parseInt(number);
            int element = array[index];
            int result = 100 / parsed;
            System.out.println("Success! Parsed: " + parsed +
                               " | Array element: " + element +
                               " | 100 / " + parsed + " = " + result);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException | ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            System.out.println("Processing complete");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[] array = {10, 20, 30};

        System.out.println("--- Test 1: NumberFormatException ---");
        processInput("abc", array, 1);

        System.out.println("--- Test 2: ArrayIndexOutOfBoundsException ---");
        processInput("5", array, 10);

        System.out.println("--- Test 3: ArithmeticException ---");
        processInput("0", array, 1);
    }
}
//c) — what is try-with-resources:

//Try-with-resources automatically closes a resource like a file or database connection when the try block finishes, even if an exception occurs. You don't need to manually call close() in a finally block. 
