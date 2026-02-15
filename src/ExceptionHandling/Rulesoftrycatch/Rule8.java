package ExceptionHandling.Rulesoftrycatch;

public class Rule8 {
    //we can define the
    public static void main(String[] args) {
        try {
            System.out.println(10/0);
        }finally {
            //it is used the closing the file,closing the connection
            //whether is handle or not handle the exception that time used finally block
            System.out.println("finally block");
        }
    }
}
