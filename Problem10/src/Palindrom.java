import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;

public class Palindrom {

    /*
     * შემოდის ფუნქცია: private static boolean isPalindrome (String palidromeCheck){}
     * არის თუ არა პალინდრომი? ანუ წინიდანაც და უკნიდანაც იკითხება თუ არა ერთნაირად.
     * private static boolean isPalindrome (String palidromeCheck){}
     * მაგალითად: აბა
     *            tenet
     */


    private static boolean isPalindrome (String palidString){
        System.out.println("--------------- Palindrome Checker ---------------");
        int wordLength = palidString.length(); // 0 1 2 3 4
        for (int i = 0; i < wordLength/2; i++){  // a b c f k
            if (palidString.charAt(i) != palidString.charAt(palidString.length()-i-1)) {
                return false;
            }
        }
        return true;
    }




    private static void wordsToCheck(){
        String pal1 = "aba";
        String pal2 = "ragaca";
        String pal3 = "TeneT";
        String pal4 = "sityva";
        String pal5 = "rogor";

        System.out.println("'" + pal1 + "'" + " is Palindrome: " + isPalindrome(pal1));
        System.out.println("'" + pal2 + "'"  + " is Palindrome: " + isPalindrome(pal2));
        System.out.println("'" + pal3 + "'"  + " is Palindrome: " + isPalindrome(pal3));
        System.out.println("'" + pal4 + "'"  + " is Palindrome: " + isPalindrome(pal4));
        System.out.println("'" + pal5 + "'"  + " is Palindrome: " + isPalindrome(pal5));
    }


    private static boolean isPalidrome2(String str) {
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--)
            reverse += str.charAt(i);

        return str.equals(reverse);
    }



    public static void main(String[] args) {
        wordsToCheck();
    }

}
