// -----------------------------
// Example of throw and throws
// -----------------------------

class LicenseCheck {
    // Method declares it may throw an exception
    public void giveCar(String license) throws Exception {
        if (license == null || license.isEmpty()) {
            // Manually throwing an exception
            throw new Exception("🚫 No License Found! Can't give car.");
        } else {
            System.out.println("✅ Car given successfully. Drive safe!");
        }
    }
}

public class ThrowThrowsDemo {
    public static void main(String[] args) throws InterruptedException {
        LicenseCheck lc = new LicenseCheck();
        doStuff();

//        try {
//            // Case 1: With valid license
//            lc.giveCar("AB12345");
//
//            // Case 2: With no license (will throw exception)
//            lc.giveCar("");
//        }
//        catch (Exception e) {
//            // Handle exception
//            System.out.println("⚠️ Exception caught: " + e.getMessage());
//        }
//        finally {
//            // Cleanup code
//            System.out.println("🔒 End of program. Car system closed.");
//        }

//        int bookCount=0;
//        int totalPrice=100;
//
//        if(bookCount==0){
//            throw new ArithmeticException("Cannot divide total price by zero");
//        }
//
//        int priceBook=totalPrice/bookCount;
//        System.out.println("Each book costs: "+ priceBook);


    }
//    public static void doStuff() throws InterruptedException{
//        doMoreStuff();
//    }
//    public static void doMoreStuff() throws InterruptedException{
//        Thread.sleep(1000);
//    }

    public static void enroll(String name,int age) throws TooYoungException{
        if(age<15){
            throw new TooYoungException("Sorry "+ name + " , you're")
        }
    }
}
class TooYoungException extends RuntimeException{
    public TooYoungException(String message){
        super(message);
    }
}

class TooOldException extends RuntimeException{
    public TooOldException(String message){
        super(message);
    }
}
