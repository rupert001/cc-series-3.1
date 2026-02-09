
import java.util.ArrayList; import java.util.LinkedList;

// java collections 2

class sample6 {

    static void method1 () {    // Array Lists

        ArrayList<Integer> contacts = new ArrayList<>();

        contacts.add(97255); contacts.add(92254);

        for (int x = 0; x < contacts.size(); x++)
        {
            System.out.println("Num >> " +contacts.get(x));
        }
    }

    static void method2 () {    // Linked Lists

        LinkedList<String> address = new LinkedList<>();

        address.addLast("abcde"); address.addFirst("vwxyz");

        for (int x = 0; x < address.size(); x++)
        {
            System.out.println("Add >> " +address.get(x));
        }
    }
}

public class Prelims6 {

    public static void main(String[] args) {

        System.out.println("\nArrayList"); sample6.method1();

        System.out.println("\nLinkedList"); sample6.method2();
        
    }
}
