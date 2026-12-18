import java.util.Scanner;

public class primeornot {
    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);

        System.out.println("Enter the Number : ");
        int number = userInput.nextInt();

        if (number <= 1) {
            System.out.println("Number is Not Prime");
            return;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                System.out.println("Number : " + number + " is Not Prime");
                return;
            }
        }

        System.out.println("Number : " + number + " is Prime");

        userInput.close();
    }
}
