import java.util.Scanner;

/*
 * The continuation of the assignment 4.
 * The code will continue from the Prime number identifier
 */

public class Assignment4 {
    //------------------------------input number------------------------------
    private static int getInputNumber() {
        Scanner a = new Scanner(System.in);
        return a.nextInt();
    }

    //------------------------------Prime Number identifier------------------------------
    private static boolean getPrimeNumber () {
        int n = getInputNumber();
        for (int i = 2; i < n; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    //------------------------------Prints Whether or not a number is prime------------------------------
    private static void getPrimeResult () {
        int k = getInputNumber();
        if (k == 0 || k == 1) {
            System.out.println("The number - " + k + " I neither prime nor composite");
        } else {
            if(getPrimeNumber())
                System.out.println("The entered number - " + k + " is a prime number");
            else
                System.out.println("The entered number - " + k + " is composite");
        }
    }



    //-------------------------Main Function-------------------------
    public static void main(String[] args) {
        System.out.print("Please enter a number: ");
        getPrimeResult();
    }
}
