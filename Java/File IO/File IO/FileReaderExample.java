import java.io.*;

public class FileReaderExample
{
   public static void main(String[] args) throws IOException
   {
      FileReader fr = new FileReader("abc.txt");
      int ch = 0;
      
      while((ch = fr.read()) != -1) {
         System.out.print((char)ch);
      }

      fr.close();
   }
}