public class MethodChain {

    public static void methodB() {
        throw new ArithmeticException("Division by zero");
    }

    public static void methodA() {
        try {
            methodB();
        } catch (ArithmeticException e) {
            System.out.println("methodA caught: " + e.getMessage());
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            methodA();
        } catch (ArithmeticException e) {
            e.printStackTrace();
        }
    }
}
//b) — purpose of rethrowing an exception:

//Rethrowing allows a method to handle part of the exception (like logging it) while still passing it up to the caller to handle further. In a real application you would use it when a lower layer like a database method catches an error, logs it, then rethrows it so the upper layer like the UI can display a friendly message to the user.

//c) — difference between Exception and RuntimeException:

//Exception is a checked exception — the compiler forces you to either catch it or declare it with throws. RuntimeException is unchecked — the compiler does not force you to handle it. Example of Exception: IOException which occurs when reading a file fails. Example of RuntimeException: ArithmeticException which occurs when dividing by zero.
