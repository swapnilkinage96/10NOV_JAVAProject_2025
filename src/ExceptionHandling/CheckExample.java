package ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class CheckExample {
    public  static void main(String[] args){


        try {
            FileInputStream F=new FileInputStream("C:\\Users\\Dell\\Desktop\\Swapnil Resume For QA\\Bangalor_Resume");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
