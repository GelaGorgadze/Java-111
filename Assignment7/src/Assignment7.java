public class Assignment7 {

    // -------------------------------- Helper Functions --------------------------------
    private static void printArray(int[] a){
        for (int elem:a)
            System.out.print(elem + " ");
        System.out.println();
    }


    /*
     * დაწერეთ ფუნქცია private static int countPositives(int[] a),
     * რომელიც აბრუნებს რიცხვს თუ რამდენი დადებითი ელემენტია გადაცემულ მასივში
     */

    private static void firstProblem() {
        System.out.println("-------------------------------- First Problem --------------------------------");
        int[] arr = {-1, 4, 10, -17, -21, 25, 20};
        printArray(arr);
        int posit = countPositives(arr);
        System.out.println("The current array has " + posit + " positive elements");
        System.out.println();
    }

    private static int countPositives(int[] a){
        int sum = 0;
        for (int j : a)
            if (j > 0)
                sum += 1;

        return sum;
    }


    // -------------------------------- Main Function --------------------------------
    public static void main(String[] args) {
    firstProblem();
    }
}
