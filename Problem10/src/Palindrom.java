public class Palindrom {

    /*
     * შემოდის ფუნქცია: private static boolean isPalindrome (String palidromeCheck){}
     * არის თუ არა პალინდრომი? ანუ წინიდანაც და უკნიდანაც იკითხება თუ არა ერთნაირად.
     * private static boolean isPalindrome (String palidromeCheck){}
     * მაგალითად: აბა
     *            tenet
     */


    private static boolean isPalindrome (String palindromeCheck){
        System.out.println("--------------- Palindrome Checker ---------------");
        int wordLength = palindromeCheck.length();
        for (int i = 0; i < wordLength; i++){
            for (int j = wordLength-1; j >= 0; j--){
                if (palindromeCheck.charAt(i) == palindromeCheck.charAt(j)) {
                    return true;
                }
            }
        }
        return true;
    }

    private static void wordsToCheck(){
        String pal1 = "aba";
        String pal2 = "ragaca";
        String pal3 = "TeneT";
        String pal4 = "sityva";
        String pal5 = "racecar";

        System.out.println("'" + pal1 + "'" + " is Palindrome: ");
        isPalindrome(pal1);
        System.out.println("'" + pal2 + "'"  + " is Palindrome: ");
        isPalindrome(pal2);
        System.out.println("'" + pal3 + "'"  + " is Palindrome: ");
        isPalindrome(pal3);
        System.out.println("'" + pal4 + "'"  + " is Palindrome: ");
        isPalindrome(pal4);
        System.out.println("'" + pal5 + "'"  + " is Palindrome: ");
        isPalindrome(pal5);
    }

    public static void main(String[] args) {
        wordsToCheck();
    }

}
