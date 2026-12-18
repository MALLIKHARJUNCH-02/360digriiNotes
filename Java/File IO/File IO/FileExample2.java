import java.io.*;

public class FileExample2
{
   public static void main(String[] args) 
   {
      File f = new File("d:\\work\\temp");

      System.out.println(f);
      f.mkdir();
      System.out.println("exists = " + f.exists());
      //f.delete(); 
      System.out.println("isDirectory = " + f.isDirectory());
      System.out.println("isHidden = " + f.isHidden()); 
      System.out.println("getParent = " + f.getParent());
      System.out.println(f.getName());
   }
}