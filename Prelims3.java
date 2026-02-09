
// Inheritance 1, parent-child

class sample3_1 {

    static int stat1 = 20, stat2 = 40;
    public int xstt1 = 25, xstt2 = 50;

    void method1 () {
        int result = stat1 + stat2 + xstt1 + xstt2;
        System.out.println("\n>> " +result);
    }
}

class sample3_2 extends sample3_1 {
    // parent class content is accesible

    void method2 () {
        int result = stat1 * stat2 - xstt1 - xstt2;
        System.out.println("\n>> " +result);
    }
}

public class Prelims3 {

    public static void main(String[] args) {

        // Instantation of the child class
        sample3_2 object = new sample3_2();

        object.method1(); object.method2();
    }
}