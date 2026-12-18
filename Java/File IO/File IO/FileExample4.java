import java.io.*;

public class FileExample4
{
   public static void main(String[] args)
   {
      File f = new File("stories");

      String[] str = f.list();

      for(int i=0;i<str.length;i++) {
         System.out.println(str[i]);
      }
   }
}