import java.io.*;

public class FileReaderBufferedReaderExample
{
   public static void main(String[] args) throws IOException
   {
      FileReader fr = new FileReader("abc.txt");
      BufferedReader br = new BufferedReader(fr);
      String str = null;
      
      while((str = br.readLine()) != null) {
         System.out.println(str);
      }

      br.close();
   }
}