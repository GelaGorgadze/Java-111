import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Assignment8 {

    //--------------- Helper Functions ---------------
    private static int getInputNumber() {
        Scanner N = new Scanner(System.in);
        System.out.print("Please enter a number: ");
        return N.nextInt();
    }

    private static void getStackOfIntegers(Stack<Integer> list) {
        for (int a: list)
            System.out.print(a + " ");
        System.out.println();
    }

    private static void printListIntegers(ArrayList<Integer> list) {
        for (Integer i : list)
            System.out.print(i + " ");
        System.out.println();
    }

    private static void printListOfStrings(ArrayList<String> list) {
        for (String string : list)
            System.out.print(string + " ");
        System.out.println();
    }

}
