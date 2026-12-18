
import java.util.*;

public class StringPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The String : ");
        String str = sc.nextLine();

        // String rev = new StringBuilder(str).reverse().toString();

        // if (str.equals(rev)) {
        // System.out.println("Is Palindrome");
        // } else {

        // System.out.println("Not PalinDrome");
        // }

        int left = 0;
        int right = str.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {

            if (str.charAt(left) != str.charAt(right)) {
                isPalindrome = false;
            }

            left++;
            right--;
        }

        if (isPalindrome) {
            System.out.println("Is Palindrome");
        } else {
            System.out.println("Is Not PalinDrome");
        }

        sc.close();
    }
}
