package FileHandling;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class filecreation {
    public static void main(String[] args) throws IOException {


        File f = new File("C:\\Users\\Dell\\Desktop\\Swapnil Resume For QA\\swapnil.txt");
        {
            //f.createNewFile();
        }
//        FileWriter fw = new FileWriter(f);
//        fw.write("How swapnil ,how are you ?");
//        fw.close();
      //  System.out.println("How swapnil ,how are you ?");
        FileReader FR=new FileReader(f);
        int ch;
        while ((ch=FR.read())!=-1){
            System.out.println((char) ch);
        }FR.close();
    }
}
