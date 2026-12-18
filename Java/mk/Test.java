import java.util.*;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String : ");
        String input = sc.nextLine();
        StringBuffer reversedStr = new StringBuffer(input).reverse();
        StringBuffer resultStr = new StringBuffer("");
        for(int i=0;i<reversedStr.length();i++){
        resultStr.append(reversedStr.charAt(i));
        if(i!=reversedStr.length()-1){
        resultStr.append("-");
        }
        }
        System.out.println(resultStr);

        // StringBuffer resultStr = new StringBuffer("");

        // for(int i=input.length()-1;i>=0;i--){
        //     resultStr.append(input.charAt(i));

        //     if(i!=0){
        //         resultStr.append("-");
        //     }
        // }

        // System.out.println(resultStr);
        sc.close();
    }
}