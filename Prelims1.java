
// static, non-static fields

class sample1 {

    static int stat1 = 20, stat2 = 40;
    public int xstt1 = 25, xstt2 = 50;

}

public class Prelims1 {

    public static void main(String[] args) {

        // Static fields are called directly
        System.out.println("\nvar1: " +sample1.stat1);
        System.out.println("var2: " +sample1.stat2);
        
        sample1 object = new sample1(); 

        System.out.println("\nvar1: " +object.xstt1);
        System.out.println("var2: " +object.xstt2);
    }
} 

