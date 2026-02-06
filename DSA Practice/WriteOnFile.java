
/* write on File */
import java.io.*;

public class WriteOnFile {
    public static void main(String args[]) {
        try {
            FileWriter f = new FileWriter("C:\\Users\\HP\\OneDrive\\Desktop\\NewFile.txt");
            try{
                f.write("class NewFile{\n\tpublic static void main(String args[]){\n\t\tSystem.out.println(\"Hello World\");\n\t}\n}");
            }finally{
                f.close();
            }
        } catch (IOException e) {
            System.out.println(e);
        }

    }
}