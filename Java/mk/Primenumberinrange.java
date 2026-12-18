import java.util.Scanner;

public class Primenumberinrange {
    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);

        System.out.println("Entre the Lower Limit : ");
        int lowerLimit = userInput.nextInt();

        System.out.println("Enter The Higher Limit : ");
        int higherLimit = userInput.nextInt();

        System.out.println();
        for (int i = lowerLimit; i <= higherLimit; i++) {

            if (i <= 1) {
                continue;
            }

            boolean isPrime = true;

            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(i + "\t");
            }
        }

        userInput.close();
    }
}
