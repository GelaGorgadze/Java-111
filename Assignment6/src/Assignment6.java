public class Assignment6 {

    /*
     * დაწერეთ ფუნქცია private static int countAvarage(int[] a),
     * რომელიც იღებს ინტების მასივს და აბრუნებს ამ მასივში ელემენტების საშუალოს.
     */
    private static float countAverage() {
        System.out.println("The current array contains numbers: 1, 4, 7, 12, 18, 29");
        int[] a = {1, 4, 7, 12, 18, 29};
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        float result = sum;
        System.out.println("The average number of the array's elements is: " + result / a.length);
        return 0;
    }


    /*
     * 2. დაწერეთ ფუნქცია private static int findIndex(int[] a, int toFind),
     * რომელიც იღებს ინტების მასივსა და რიცხვს.
     * ამ ფუნქციამ უნდა დააბრუნოს გადმოცემული რიცხვი რომელ ინდექსზე დგას,
     * თუ ასეთი რიცხვი არ არის მასივში მაშინ უნდა დააბრუნოს -1. მაგალითად:
     * findIndex({34, 221, 23, 43}, 221) -> 1.
     * findIndex({34, 221, 23, 43}, 34) -> 0.
     * findIndex({34, 221, 23, 43}, 123) -> -1.
     */

    private static int findIndex() {
        System.out.println("******** The current array contains numbers: 34, 221, 23, 43 *********");
        int[] a = {34, 221, 23, 43};
        int toFind1 = 221;
        System.out.println("-----------------------------Find Index 1-----------------------------");
        System.out.println("If the array contains the number: " + toFind1 + ", the result will be its index");
        for (int i = 0; i < a.length; i++) {
            if (a[i] == toFind1) {
                System.out.println("The index of the number " + toFind1 + " is: " + i);
            }
        }

        System.out.println("-----------------------------Find Index 0-----------------------------");
        int toFind0 = 34;
        System.out.println("If the array contains the number: " + toFind0 + ", the result, will be its index");
        for (int i = 0; i < a.length; i++) {
            if (a[i] == toFind0) {
                System.out.println("The index of the number " + toFind0 + " is: " + i);
            }
        }

        System.out.println("----------------------------Find Index  -1----------------------------");
        int toFindNeg1 = 123;
        System.out.println("If the array contains the number: " + toFindNeg1 + ", The result will be the index: -1");
        for (int i = 0; i < a.length; i++) {
            if (a[i] == toFindNeg1) {
                System.out.println("The result is: " + i);
            }
        }
        System.out.println("The result is: -1");
        return 0;
    }


    /*
     * დაწერეთ ფუნქცია private static int min(int[] a),
     * რომელიც იღებს ინტების მასივს და აბრუნებს მასში მინიმალურ ელემენტს.
     */

    private static int minFinder() {
        int[] a = {34, 221, 23, 43};
        int num = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] < num) num = a[i];
        }
        System.out.println("Minimum number is: " + num);
        return 0;
    }


    /*
     * დაწერეთ ფუნქცია private static int max(int[] a), რომელიც იღებს ინტების მასივს
     * და აბრუნებს მასში მაქსიმალურ ელემენტს
     */

    private static int maxFinder() {
        int[] a = {34, 221, 23, 43};
        int num = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > num) num = a[i];
        }
        System.out.println("Maximum number is: " + num);
        return 0;
    }


    //-------------------------------------------Main Function---------------------------------------

    public static void main(String[] args) {
        System.out.println("--------------------------Average Calculator--------------------------");
        countAverage();
        System.out.println();
        System.out.println("------------------------------Find Index------------------------------");
        findIndex();
        System.out.println();
        System.out.println("******** The current array contains numbers: 34, 221, 23, 43 *********");
        System.out.println("-------------------------------Find Min-------------------------------");
        minFinder();
        System.out.println();
        System.out.println("-------------------------------Find Max-------------------------------");
        maxFinder();
    }
}