import java.io.*;

public class FileWriterExample
{
   public static void main(String[] args) throws IOException
   {
      FileWriter fw = new FileWriter("xyz.txt", true);

      fw.write('$');
      fw.write("\n");
      fw.write("bangalore");
      fw.write("\n");
      char[] ch = {'h','e','l','l','o'};
      fw.write(ch);
      fw.write("\n");

      fw.close();
   }
}