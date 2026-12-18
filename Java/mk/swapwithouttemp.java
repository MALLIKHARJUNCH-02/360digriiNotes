import java.util.Scanner;


public class swapwithouttemp {

    public static void main(String args[]){

        Scanner userInput = new Scanner(System.in);

        System.out.println("Enter Number a : ");
        int a = userInput.nextInt();

        System.out.println("Enter Number b : ");
        int b = userInput.nextInt();

        a = a + b;
        b = a-b;
        a=a-b;
        System.out.println("a : "+a);
        System.out.println("b : "+ b);

        userInput.close();

    }
    
}
