

public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        System.out.println("Program started...");

        try {
            int a = 10;
            int b = 0;
            int result = a / b;   // This line will cause ArithmeticException
            System.out.println("Result: " + result);
        } 
        catch (ArithmeticException e) {
            System.out.println("Exception caught: Cannot divide by zero!");
        } 
        catch (Exception e) {
            System.out.println("General exception: " + e.getMessage());
        } 
        finally {
            System.out.println("Finally block executed — cleaning up resources.");
        }

        System.out.println("Program ended normally.");
    }
}