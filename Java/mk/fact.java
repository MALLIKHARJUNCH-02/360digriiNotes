import java.util.Scanner;

public class fact {
    public static void main(String[] args) {
        Scanner userinput = new Scanner(System.in);

        System.out.println("Enter the number to find factorial : ");
        int number = userinput.nextInt();

        int fact = 1;
        
        for(int i=number;i>0;i--){
            fact *= i;
        }

        System.out.println("Factorial of the Given Number [ " + number + " ] is : " + fact);

        userinput.close();
    }   

}
