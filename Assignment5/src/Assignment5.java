import java.util.Scanner;

public class Assignment5 {
    //-------------------------Number Scanner-------------------------
    private static int getInputNumber () {
        Scanner a = new Scanner(System.in);
        return a.nextInt();
    }


    /*
     * Prints whether or not entered number is included in the array
     */

    private static boolean getNumberCheck () {
        int[] array = {1, 5, 12, 50, 71};
        int n = getInputNumber();
        boolean t = true;
        boolean f = false;
        for (int i = 0; i < array.length; i++) {
            if (n == array[i]) {
                System.out.println(t);
                break;
            } else System.out.println(f);
            break;
        }
        return true;
    }


    /*
     * Prints whether or not array's first and last numbers are same.
     */

    //-------------------------Array one-------------------------
    private static boolean getNumberCheckTrue () {
        int[] array = {1, 3, 5, 1};
        boolean t = true;
        boolean f = false;
            if (array[0] == array[3]) {
                System.out.println(t);
            } else System.out.println(f);
        return t;
    }

    //-------------------------Array Two-------------------------
    private static boolean getNumberCheckFalse () {
        int[] array = {1, 3, 5, 9};
        boolean t = true;
        boolean f = false;
        if (array[0] == array[3]) {
            System.out.println(t);
        } else System.out.println(f);
        return t;
    }

    //-------------------------Arrays with Forewords-------------------------
    private static void getFirstLast () {
        System.out.println("The array contains numbers: 1, 3, 5, 1");
        getNumberCheckTrue();
        System.out.println(" ");
        System.out.println("The array contains numbers: 1, 3, 5, 9");
        getNumberCheckFalse();
    }



    /*
     * Checks how many even numbers are in the array
     */

    //-------------------------An array with even numbers in it-------------------------
    private static void getEvenTrue () {
        int sum = 0;
        int [] array = {1, 3, 5, 10, 12, 20};
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                sum = sum + 1;
            }
        }
        System.out.println("We have " + sum +  " Even numbers in the array");
    }


    //-------------------------An array with no even numbers-------------------------
    private static void getEvenFalse () {
        int sum = 0;
        int [] array = {1, 3, 5, 79, 17, 21};
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                sum = sum + 1;
            }
        }
        System.out.println("We have " + sum + " Even numbers in the array");
    }

    private static void countEvens () {
        System.out.println("The first array contains numbers: 1, 3, 5, 10, 12, 20");
        getEvenTrue();
        System.out.println(" ");
        System.out.println("The first array contains numbers: 1, 3, 5, 79, 17, 21");
        getEvenFalse();
    }


    /*
     * Prints sum of the array's elements
     */

    private static void sumElements () {
        int [] array = {1, 3, 5, 5, 2, 8};
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
        }
        System.out.println(sum);
    }


    /*
     * Prints sum of the array's even elements
     */

    private static void sumEvenElements () {
        int [] array = {1, 3, 9, 7, 12, 8};
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            if (i % 2 == 0) {
                sum = sum + array[i];
            }
        }
        System.out.println(sum);
    }


    /*
     * Prints sum of the array's odd elements
     */
    private static void sumOddElements () {
        int [] array = {1, 3, 9, 7, 12, 8};
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            if (i % 2 == 1) {
                sum = sum + array[i];
            }
        }
        System.out.println(sum);
    }



    //-------------------------Main Function-------------------------
    public static void main(String[] args) {
        System.out.println("The array contains the numbers: 1, 5, 12, 50, 71");
        System.out.print("To check whether or not your number is included in the array please enter a number: ");
        getNumberCheck();
        System.out.println(" ");
        System.out.println("The problem will show whether or not the first and the last numbers are the same in the array: ");
        getFirstLast();
        System.out.println(" ");
        countEvens();
        System.out.println(" ");
        System.out.println("The array contains the numbers: 1, 3, 5, 5, 2, 8");
        System.out.print("The sum of the array's elements is: ");
        sumElements();
        System.out.println(" ");
        System.out.println("The array contains the numbers: 1, 3, 9, 7, 12, 8");
        System.out.print("The sum of the array's even elements is: ");
        sumEvenElements();
        System.out.println(" ");
        System.out.println("The array contains the numbers: 1, 3, 9, 7, 12, 8");
        System.out.print("The sum of the array's odd elements is: ");
        sumOddElements();
    }
}