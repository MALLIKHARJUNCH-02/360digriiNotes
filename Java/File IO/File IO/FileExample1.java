import java.io.*;

public class FileExample1
{
   public static void main(String[] args) throws IOException
   {
      File f = new File("d:\\work\\abc.txt");

      System.out.println(f);
 
      f.createNewFile();

      System.out.println("exists = " + f.exists());

      //f.delete();

      System.out.println("isfile = " + f.isFile());
      System.out.println("ishidden = " + f.isHidden());

      System.out.println("total space = " + f.getTotalSpace() + " MB");
   }
}