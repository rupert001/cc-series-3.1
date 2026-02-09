
// Abstraction classes - methods

abstract class sample7_1 {

    void cct_method1 () {         // concrete method

        System.out.println("\nParent Implementation");
    }

    abstract void abs_method1();    // to be defined
    abstract void abs_method2(); 

    static void stt_method1 () {    // static method

        System.out.println("\nDirectly called method");
    }
}

class sample7_2 extends sample7_1 {

    void abs_method1 () {   // abstract method

        System.out.println("\nChild Implementation 1");
    }

    void abs_method2 () {   // abstract method
        
        System.out.println("\nChild Implementation 2");
    }
}

public class Prelims7 {

    public static void main(String[] args) {

        sample7_2 child = new sample7_2();

        child.cct_method1(); sample7_1.stt_method1();

        child.abs_method1(); child.abs_method2();
    }
}
