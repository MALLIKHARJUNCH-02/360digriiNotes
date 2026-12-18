import java.io.*;

public class FileWriterBufferedWriterExample
{
   public static void main(String[] args) throws IOException
   {
      FileWriter fw = new FileWriter("xyz.txt", true);
      BufferedWriter bw = new BufferedWriter(fw);

      bw.write('&');
      bw.newLine();
      bw.write("hyderabad");
      bw.newLine();
      char[] ch = {'w','e','l','c','o','m','e'};
      bw.write(ch);
      bw.newLine();

      bw.close();
   }
}