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


    //-------------------------------------------Main Function---------------------------------------

    public static void main(String[] args) {
        System.out.println("--------------------------Average Calculator--------------------------");
        countAverage();
    }
}