
// static, non-static methods

class sample2 {

    static int stat1 = 15, stat2 = 20;

    sample2 () { 
        // Method can be named after the class

        System.out.println("\nInt >> " +(stat2-stat1));
    }

    static void aStaticMethod () {
        // Can only access static fields

        System.out.println("\nInt >> " +stat1);

    }

    public void nonStatMethod () {
        // Can access both static, non-stat

        System.out.println("\nInt >> " +stat1);
        System.out.println("\nInt >> " +stat2);

    }
}

public class Prelims2 {

    public static void main(String[] args) {
        
        // Static methods are called directly
        sample2.aStaticMethod();

        // Non-statics need to be instantiated
        
        sample2 object = new sample2();
        object.nonStatMethod();
    }
}