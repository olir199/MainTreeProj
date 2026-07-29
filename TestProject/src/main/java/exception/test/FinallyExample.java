package exception.test;

public class FinallyExample {
        public static int testMethod() {
            try {
                int result = 10 / 0; // Causes ArithmeticException
                return result;
            } catch (ArithmeticException e) {
                System.out.println("Catch Block Executed");
                return 1; // Return statement in catch
            } finally {
                System.out.println("Finally Block Executed");
            }
        }
        public static void main(String[] args) {
            //int result = testMethod();
            int result = testThrowExceptionMethod();
            System.out.println("Result: " + result);
        }

    private static int testThrowExceptionMethod() {
        try {
            int result = 10 / 0; // Causes ArithmeticException
            return result;
        } catch (ArithmeticException e) {
           throw new RuntimeException("Exception thrown in catch block");
        } finally {
            System.out.println("Finally Block Executed");
        }
    }
}

