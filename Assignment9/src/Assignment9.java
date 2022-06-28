import java.util.ArrayList;
public class Assignment9 {

    //--------------- Helper Functions ---------------
    private static void printListOfIntegers(ArrayList<Integer> list){
        for (int elem: list)
            System.out.print(elem + " ");
        System.out.println();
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
    private static void notAlone1(){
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
    private static void notAlone2(){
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
    private static void notAlone3(){
        System.out.println("--------------- List 3 ---------------");
        ArrayList<Integer> numList = new ArrayList<>();
        numList.add(3);
        numList.add(4);
        System.out.println("The array contains numbers: ");
        printListOfIntegers(numList);
        System.out.println("This array's elements can't be changed:");
        printFirstProblemResult(numList);
        System.out.println();
    }


    private static void printFirstProblemResult(ArrayList<Integer> numList){
        int size = numList.size();
            for (int i = 1; i < size-1; i++) {
                if (numList.get(i) != numList.get(i - 1) || numList.get(i) != numList.get(i + 1)) {
                    if (numList.get(i - 1) < numList.get(i + 1)) {
                        numList.set(i, numList.get(i + 1));
                    } else {
                        numList.set(i, numList.get(i - 1));
                    }
                }
            }
        printListOfIntegers(numList);
    }


    //--------------- First problem - final result ---------------
    private static void firstProblem() {
        notAlone1();
        notAlone2();
        notAlone3();
    }

    
    public static void main(String[] args) {
        firstProblem();
    }
}
