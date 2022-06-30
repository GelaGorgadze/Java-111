import java.util.ArrayList;
public class Assignment9Main {

    //--------------- Helper Functions ---------------
    private static void printListOfIntegers(ArrayList<Integer> list) {
        for (int elem : list)
            System.out.print(elem + " ");
        System.out.println();
    }

    private static void printListOfInts(int[] list) {
        System.out.println("The array's elements are: ");
        for (int elem : list)
            System.out.print(elem + " ");
        System.out.println();
    }

    private static void getAlone(ArrayList<Integer> numList, int i){
        if (numList.get(i) != numList.get(i - 1) || numList.get(i) != numList.get(i + 1)) {
            if (numList.get(i - 1) < numList.get(i + 1)) {
                numList.set(i, numList.get(i + 1));
            } else {
                numList.set(i, numList.get(i - 1));
            }
        }
    }


    /*
     * ვთქვათ, რომ ელემენტი “მარტოა” მაშინ, თუ ამ ელემენტის წინა და
     * მომდევნო ელემენტები განსხვავებულია მისგან.
     * დააბრუნეთ ისეთი მასივი, სადაც ყოველი გადმოცემული რიცხვი
     * (რომელიც მარტოა) ჩანაცვლდება მისი მეზობელი რიცხვებიდან მაქსიმალურით.
     * მაგალითად: notAlone([1, 2, 3]) -> [1, 3, 3];
     *            notAlone([1, 2, 3, 2, 5, 2]) -> [1, 3, 3, 5, 5, 2];
     *            notAlone([3, 4]) -> [3, 4];
     */


    //--------------- First list code ---------------
    private static void notAlone1() {
        System.out.println("--------------- List 1 ---------------");
        ArrayList<Integer> numList = new ArrayList<>();
        numList.add(1);
        numList.add(2);
        numList.add(3);
        System.out.println("The array contains numbers: ");
        printListOfIntegers(numList);
        System.out.println("The array's element: 2 is alone.");
        System.out.println("It will be changed into the biggest element of it's neighbours: ");
        printFirstProblemResult(numList);
        System.out.println();
    }


    //--------------- The 2rd list code ---------------
    private static void notAlone2() {
        System.out.println("--------------- List 2 ---------------");
        ArrayList<Integer> numList = new ArrayList<>();
        numList.add(1);
        numList.add(2);
        numList.add(3);
        numList.add(2);
        numList.add(5);
        numList.add(2);
        System.out.println("The array contains numbers: ");
        printListOfIntegers(numList);
        System.out.println("The array's element: 2 (at index 1 and at index 3) is alone.");
        System.out.println("It will be changed into the biggest element of it's neighbours: ");
        printFirstProblemResult(numList);
        System.out.println();
    }


    //--------------- The 3rd list code ---------------
    private static void notAlone3() {
        System.out.println("--------------- List 3 ---------------");
        ArrayList<Integer> numList = new ArrayList<>();
        numList.add(3);
        numList.add(4);
        System.out.println("The array contains numbers: ");
        printListOfIntegers(numList);
        System.out.println("This array's elements can't be changed:");
        printFirstProblemResult(numList);
    }


    private static void printFirstProblemResult(ArrayList<Integer> numList) {
        int size = numList.size();
        for (int i = 1; i < size - 1; i++) {
            getAlone(numList, i);
        }
        printListOfIntegers(numList);
    }


    //--------------- First problem - final result ---------------
    private static void firstProblem() {
        notAlone1();
        notAlone2();
        notAlone3();
        System.out.println();
    }


    /*
     * დაწერეთ zeroMax(int[] nums) ფუნქცია, რომელშიც ყველა 0-იანი შეიცვლება
     * მასივში ყველაზე დიდი კენტი მნიშვნელობით, რაც ამ 0-იანის მარჯვნივ დგას.
     * მაგალითად: zeroMax([0, 5, 0, 5]) -> [5, 5, 3, 3];
     *            zeroMax([0, 4, 0, 3]) -> [3, 4, 3, 3];
     *            zeroMax([0, 1, 0]) -> [1, 1, 0];
     */


    private static void getZeroToOddFromRightSide(int[] nums) {
        int numsLength = nums.length;
        System.out.println("After replacing zeros: ");
        for (int i = 0; i < numsLength; i++) {
            if (nums[i] == 0) {
                try {
                    for (int j = i + 1; j < numsLength; j++) {
                        if (nums[j] % 2 == 1) {
                            nums[i] = nums[j];
                        }
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    break;
                }
            }
        }
        printListOfInts(nums);
    }


    private static void secondProblem() {
        System.out.println("--------------- Second Problem ----------------");
        int[] nums1 = {0, 5, 0, 5};
        int[] nums2 = {0, 4, 0, 3};
        int[] nums3 = {0, 1, 0};
        System.out.println("--------------- List 1 ----------------");
        printListOfInts(nums1);
        getZeroToOddFromRightSide(nums1);
        System.out.println("--------------- List 2 ----------------");
        printListOfInts(nums2);
        getZeroToOddFromRightSide(nums2);
        System.out.println("--------------- List 3 ----------------");
        printListOfInts(nums3);
        getZeroToOddFromRightSide(nums3);
        System.out.println();
    }


    /*
     * შემოგვდის სტრინგი. დაწერეთ პროგრამა, რომელიც გამოიკვლევს
     * ფრჩხილები “{“, “}”, “(“, “)”, “[“, “]” სწორადაა თუ არა გახსნილ-დახურული.
     მაგალითად: String str = “[()]{}{[()]} -> Balanced
     *          String str = “[(])” -> Not Balanced
     */


    public static void main(String[] args) {
        /*firstProblem();*/
        secondProblem();
    }
}

