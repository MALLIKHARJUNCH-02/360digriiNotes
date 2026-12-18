import java.io.*;

public class PrintWriterExample
{
   public static void main(String[] args) throws FileNotFoundException
   {
      PrintWriter pw = new PrintWriter("test.txt");

      pw.println("hello");
      pw.println('@');
      pw.println(10);
      pw.println(2.5);
      pw.println(true);
      char[] ch = {'w','e','l','c','o','m','e'};
      pw.println(ch);

      pw.close();
   }
}