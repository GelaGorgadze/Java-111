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

    /*
     * 1-დან 10-მდე რიცხვებისთვის გამოიტანეთ მათი სიტყვითი დასახელება მაგალითად:
     * 1: one
     * 2: two
     * 3: three
     * და ა.შ
     */

    private static void getNum(){
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);
        numbers.add(8);
        numbers.add(9);
        numbers.add(10);
        printListIntegers(numbers);
    }

    private static void getNumName(){
        ArrayList<String> numNames = new ArrayList<>();
        numNames.add("One");
        numNames.add("Two");
        numNames.add("Three");
        numNames.add("Four");
        numNames.add("Five");
        numNames.add("Six");
        numNames.add("Seven");
        numNames.add("Eight");
        numNames.add("Nine");
        numNames.add("Ten");
        printListOfStrings(numNames);
    }



    public static void main(String[] args) {
        getIntegerList();
    }

}
