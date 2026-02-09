
// Inheritance 2, Upcasts - Downcasts

class Superclass {

    public Superclass () {

        System.out.println("\nSuperclass constructor");
    }
    
    void method1 () {

        System.out.println("\nSuperclass method 1");
    }

    static void method2 () {

        System.out.println("\nSuperclass static");
    }
}

class Subclass extends Superclass {

    public Subclass () {
        
        System.out.println("\nSubclass constructor");
    }
    
    void method1 () {

        System.out.println("\nSubclass method 1");
    }

    static void method2 () {
        
        System.out.println("\nSubclass static");
    }

    void methodX () {

        System.out.println("\nSubclass method X");
    }
}

public class Prelims11 {

    public static void main(String[] args) {
        
        // UPcast of Subclass -> Superclass
        Superclass Ref1 = new Subclass();  
        
        // Will output constructor of supClass, subClass
        
        Ref1.method1();
        // Will output method contained in subClass


        // Ref1.methodX(); not available to the supClass
        // Ref1.method2(); will output supClass method
         

        // Downcast to access subclass specific methods
        Subclass Ref2 = (Subclass) Ref1;  
        
        Ref2.methodX();                 
    }
}
