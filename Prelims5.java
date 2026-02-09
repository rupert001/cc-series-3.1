
// java collections 1

class sample5 {

    static void method1 () {

        System.out.println("\n1D array >>"); 

        int arr1[] = {10, 15, 20, 25};

        int arr2[] =  new int[4]; // declaration

        for (int x = 0; x < arr1.length; x++)
        {
            arr2[x] = arr1[x]; // initialization 
            
            System.out.print(" "+arr2[x]);
        }

        System.out.println();

        for (int num : arr2)    // enhanced loop
        {
            System.out.print(" "+num);
        }
    }

    static void method2 () {

        System.out.println("\n\n2D array >>"); 

        int[][] arr1 = {{10, 15}, {20, 25}};

        for (int x = 0; x < arr1[0].length; x++)
        {
            for (int y = 0; y < arr1[1].length; y++)
            {
                System.out.print(" "+arr1[x][y]);
            }
        }

        System.out.println();   // enhanced loop

        for (int row[] : arr1)  // number of rows
        {
            for (int num : row) // number of cols
            {
                System.out.print(" "+num);
            }
        }
    }
}

public class Prelims5 {

    public static void main(String[] args) {

        sample5.method1(); sample5.method2();   
    }
}