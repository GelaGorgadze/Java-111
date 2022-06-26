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

    /*
     * შემოგვდის N. შემდეგ შემოგვდის N ცალი რიცხვი.
     * დაბეჭდეთ ეს რიცხვები, შებრუნებული თანმიმდევრობით.
     */

    //--------------- Print list of Integers ---------------

    private static void getIntegerList() {
        System.out.println("--------------- First Problem ---------------");
        System.out.print("to define the data structure's size ");
        Stack<Integer> list = new Stack<>();
        int n = getInputNumber();
        System.out.println("To print current list of integers");
        for (int i = 0; i < n; i++)
            list.push(getInputNumber());

        System.out.println("The current Stack includes numbers: ");
        getStackOfIntegers(list);
        System.out.println();
        System.out.println("Backward list of the numbers is: ");
        for (int i = 0; i < n; i++)
            System.out.print(list.pop() + " ");
        System.out.println();
        System.out.println();
    }


    public static void main(String[] args) {
        getIntegerList();
    }

}
