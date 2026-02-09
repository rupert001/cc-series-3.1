
// Method Override, Overload

class sample4_1 {

    // method must be non non-static, non-final
    void method1 (int A, int B) {
        System.out.println("\nInitial method");
    }
}

class sample4_2 extends sample4_1 {

    @Override // Implementation can be modified
    void method1 (int A, int B) {

        sample4_1 x = new sample4_1(); x.method1(1, 2);

        System.out.println("\nOverriden method");
        System.out.println("\n>> "+A+" "+B);
    }
    
    // @Overload, Parameters must be different
    // Method can have the same return type
    void method1(double A, double B) {

        System.out.println("\nOverloaded method");
        System.out.println("\n>> "+A+" "+B);
    }
}


public class Prelims4 {

    public static void main(String[] args) {

        sample4_2 object = new sample4_2();

        object.method1(150, 2575); 
        object.method1(0.5, 2.25);   
    }
}