// class overloadingExample{

//     public void add(int a, int b){

//         System.out.println(a + b);
//     }

//     public void addfloat(float a, float b){
//         System.out.println(a + b);
//     }
// }


public class Malli {

    // Method to check if two strings are anagrams
    public static boolean areAnagrams(String str1, String str2) {
        // Remove spaces and convert to lowercase for case-insensitive comparison
        str1 = str1.replaceAll("\\s", "").toLowerCase();
        str2 = str2.replaceAll("\\s", "").toLowerCase();
        
        // If lengths are different, they can't be anagrams
        if (str1.length() != str2.length()) {
            return false;
        }
        
        // Convert to char arrays and sort
        char[] charArray1 = str1.toCharArray();
        char[] charArray2 = str2.toCharArray();
        java.util.Arrays.sort(charArray1);
        java.util.Arrays.sort(charArray2);
        
        // Compare sorted arrays
        return java.util.Arrays.equals(charArray1, charArray2);
    }

    public static void main(String[] args) {
        
        String name = "Malli";
        
        // Test anagram checking
        String word1 = "listen";
        String word2 = "silent";
        String word3 = "hello";
        String word4 = "world";
        
        System.out.println("\"" + word1 + "\" and \"" + word2 + "\" are anagrams: " + areAnagrams(word1, word2));
        System.out.println("\"" + word3 + "\" and \"" + word4 + "\" are anagrams: " + areAnagrams(word3, word4));
    }
}