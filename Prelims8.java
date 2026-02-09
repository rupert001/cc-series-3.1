
// interface implementation

import java.util.Arrays;

interface sample8_1 {

    int arr1[] = {10, 15, 20}, arr2[] = {35, 40, 45};

    void method1 ();    // all methods are abstract
}

class sample8_2 implements sample8_1 {

    public void method1 () {    // must be public
        System.out.print("\n1st array >> ");
        System.out.println(Arrays.toString(arr1));
    }
}

class sample8_3 implements sample8_1 {
    
    public void method1 () {    // must be public
        System.out.print("\n2nd array >> ");
        System.out.println(Arrays.toString(arr2));
    }
}

public class Prelims8 {

    public static void main(String[] args) {

        sample8_2 child1 = new sample8_2();
        child1.method1(); 

        sample8_3 child2 = new sample8_3();
        child2.method1();
    }
}
