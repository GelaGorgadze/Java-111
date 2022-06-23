import java.util.Scanner;

public class Lelcture8 {
    //--------------- Scanner Function ---------------
    private static int getInputNumber(){
        Scanner ragaca = new Scanner(System.in);
        System.out.print("Sheiyvanet Ricxvi: ");
        return ragaca.nextInt();
    }

    private static void printArray(int[] a) {
        for (int i = 0; i < a.length; i++)
            System.out.print(a[i] + " ");
        System.out.println();
    }


    /*
     * 1. შემოგვდის რიცხვი, ამ რიცხვის სიგრძის მასივი გვინდა.
     * 2. შევავსოთ ეს მასივი შემოყვანილი რიცხვებით
     * 3. თითოეულ ელემენტზე გამოდის დადებითია თუ არა თუ 0-ა.
     */

    private static void firstProblem() {
        int n = getInputNumber();
        int[] a = new int[n]; // int[n] - n-ის ხელა მასივს ნიშნავს.
        for (int i = 0; i < n; i++)
            a[i] = getInputNumber();
        printArray(a);
        printResults(a);
    }

    private static void printResults(int[] a) {
        for(int i = 0; i < a.length; i++)
            if(a[i] > 0)
                System.out.println("Mocemuli ricxvi " + a[i] + " dadebitia.");
            else if(a[i] < 0)
                System.out.println("Mocemuli ricxvi " + a[i] + " uaryofitia.");
            else System.out.println("Mocemuli ricxvi " + a[i] + " arc dadebitia da arc uaryofiti.");
    }


    public static void main(String[] args) {
        firstProblem();
    }
}
