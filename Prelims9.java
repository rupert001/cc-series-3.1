
// Encapsulation - Constructors

class Sample9_1 {

    private  int privField1, privField2;

    Sample9_1 (int privField1, int privField2) {

        this.privField1 = privField1;
    
        this.privField2 = privField2;
    }

    int getPrivate1 () { return privField1;}    // getter

    int getPrivate2 () { return privField2;}    // getter

    void setPrivate1 (int privField1) {         // setter

        this.privField1 = privField1;
    } 
}


public class Prelims9 {

    public static void main(String[] args) {

        Sample9_1 X = new Sample9_1(25, 50);

        X.setPrivate1(15); // uses setter method

        int A = X.getPrivate1(), B = X.getPrivate2();

        System.out.println("\nA >> "+A+"  B >> "+B);

    }
}
