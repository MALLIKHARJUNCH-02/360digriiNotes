import java.util.Scanner;

public class reverseanumber {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.println("Enter The Number : "); // 123
        int number = userInput.nextInt();

        int original = number;
        int reverse = 0;
        while (original!=0) {
            
            int temp = original %10; // 1
            reverse = reverse * 10 + temp; // 32*10 + 1 = 321 
            original /= 10;     // 1

        }

        System.out.println("Reverse of the Number [ " + number + " ] is : " + reverse);

        userInput.close();
    }
}
