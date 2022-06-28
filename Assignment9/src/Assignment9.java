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


    public static void main(String[] args) {
        
    }
}
