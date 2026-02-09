
// Try - Catch, Throw/s, Exceptions

class CustomException extends Exception {

    public CustomException(String message) {

        super(message);
    }
}

public class Prelims12 {

    
    public static void riskyMethod(int value) throws CustomException {

        if (value < 0) {

            throw new CustomException("Value is < zero");
        }

        System.out.println("Value is: " + value);
    }


    public static void handleException() {

        try {

            riskyMethod(-1);  
        }

        catch (Exception e) {
            
            System.out.println("\nexception: " + e.getMessage());
        }

        finally {
            
            System.out.println("Finally block executed.");
        }
    }



    public static void throwException() {

        try {

            throw new ArithmeticException("Division by zero");
        }

        catch (ArithmeticException e) {

            System.out.println("\nexception: " + e.getMessage());
        }
        
        finally {
            
            System.out.println("Finally block executed.");
        }
    }



    public static void commonExceptions() {

        try {
            
            int x = 10 / 0;

            System.out.println(x);
        }

        catch (Exception e) {
            
            System.out.println("\nCommon exception: " + e.getMessage());
        }
    }


    public static void main(String[] args) {

        handleException();      // catches custom exception

        throwException();       // tests the catch block

        commonExceptions();     // 
    }
}
