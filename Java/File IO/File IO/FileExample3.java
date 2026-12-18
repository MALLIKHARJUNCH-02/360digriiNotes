import java.io.*;

public class FileExample3
{
   public static void main(String[] args) throws IOException
   {
      File f1 = new File("notes");
      File f2 = new File(f1, "core-java.txt");

      f1.mkdir();
      f2.createNewFile();
   }
}