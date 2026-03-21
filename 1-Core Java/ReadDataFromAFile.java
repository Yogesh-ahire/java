/*Read Data From a File */
import java.io.*;
public class ReadDataFromAFile {
    public static void main(String args[]){
        try{
            FileReader r = new FileReader("C:\\Users\\HP\\OneDrive\\Desktop\\NewFile.txt");
            try{
                int i;
                while((i = r.read())!=-1){
                    System.out.print((char)i);
                }
            }finally{
                r.close();
                System.out.println("File Closed...!");
            }
        }catch(IOException e){
            System.out.println("Exception Handled...!");
        }
    }
}
