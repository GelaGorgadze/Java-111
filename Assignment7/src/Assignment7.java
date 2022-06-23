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

    //--------------------------------Prints array and forewords --------------------------------
    private static void firstProblem() {
        System.out.println("-------------------------------- First Problem --------------------------------");
        int[] arr = {-1, 4, 10, -17, -21, 25, 20};
        printArray(arr);
        int posit = countPositives(arr);
        System.out.println("The current array has " + posit + " positive elements");
        System.out.println();
    }


    //-------------------------------- Calculates quantity of the positive elements in the array --------------------------------
    private static int countPositives(int[] a){
        int sum = 0;
        for (int j : a)
            if (j > 0)
                sum += 1;

        return sum;
    }



    /*
     * დაწერეთ ფუნქცია private static int countNegatives(int[] a),
     რომელიც აბრუნებს რიცხვს თუ რამდენი უარყოფითი ელემენტია გადაცემულ მასივში
     */

    //--------------------------------Prints array and forewords --------------------------------
    private static void secondProblem() {
        System.out.println("-------------------------------- Second Problem --------------------------------");
        int[] arr = {1, -5, 10, 3, -19, -17, 23};
        printArray(arr);
        int negat = countNegatives(arr);
        System.out.println("The current array has " + negat + " negative elements");
        System.out.println();
    }


    //-------------------------------- Calculates quantity of the negative elements in the array --------------------------------
    private static int countNegatives(int[] a){
        int sum = 0;
        for(int elem: a)
            if(elem < 0)
                sum +=1;
        return sum;
    }


    /*
     * დაწერეთ ფუნქცია private static int positivesSum(int[] a),
     * რომელიც აბრუნებს გადაცემულ მასივში დადებითი ელემენტების ჯამს
     */

    //--------------------------------Prints array and forewords --------------------------------
    private static void thirdProblem() {
        System.out.println("-------------------------------- Third Problem --------------------------------");
        int[] arr = {1, -5, 10, 3, -19, -17, 22, 37, -41};
        printArray(arr);
        int positsum = positivesSum(arr);
        System.out.println("The sum of array's positive elements is: " + positsum);
        System.out.println();
    }


    //-------------------------------- Calculates Sum of the positive elements in the array --------------------------------
    private static int positivesSum(int[] a){
        int positsum = 0;
        for(int elem: a)
            if(elem > 0)
                positsum += elem;

        return positsum;
    }

    /*
    * დაწერეთ ფუნქცია private static int negativesSum(int[] a),
    * რომელიც აბრუნებს გადაცემულ მასივში უარყოფითი ელემენტების ჯამს
    */


    //--------------------------------Prints array and forewords --------------------------------
    private static void forthProblem() {
        System.out.println("-------------------------------- Forth Problem --------------------------------");
        int[] arr = {1, -5, 17, -3, -15, 29, 11, -21, 42};
        printArray(arr);
        int negatsum = negativesSum(arr);
        System.out.println("The sum of array's positive elements is: " + negatsum);
        System.out.println();
    }


    //-------------------------------- Calculates sum of the negative elements in the array --------------------------------
    private static int negativesSum(int[] a){
        int negatsum = 0;
        for (int elem: a)
            if (elem < 0)
                negatsum += elem;

        return negatsum;
    }


    // -------------------------------- Main Function --------------------------------
    public static void main(String[] args) {
    firstProblem();
    secondProblem();
    thirdProblem();
    forthProblem();
    }
}
