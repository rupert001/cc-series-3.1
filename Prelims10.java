
// User - input : Scanner Class

import java.util.Scanner;

class Sample10_1 {

    int input1; double input2; String input3, input4;

    Sample10_1 () {

        Scanner scan = new Scanner(System.in);

        System.out.print("\nInput Int >> ");
        input1 = scan.nextInt();

        System.out.print("Input Double >> ");
        input2 = scan.nextDouble();

        scan.nextLine(); // Consumes newline char

        System.out.print("Input Str 1 >> ");
        input3 = scan.nextLine();

        System.out.print("Input Str 2 >> ");
        input4 = scan.nextLine();

        scan.close(); // closes the input stream
    }
}


public class Prelims10 {

    public static void main(String[] args) {

        Sample10_1 X = new Sample10_1();

        System.out.println("\nInt entered: "+X.input1);
        System.out.println("Double entered: "+X.input2);
        System.out.println("Str 1 entered: "+X.input3);
        System.out.println("Str 2 entered: "+X.input4);

    }
}
