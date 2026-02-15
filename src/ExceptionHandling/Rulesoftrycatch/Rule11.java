package ExceptionHandling.Rulesoftrycatch;

public class Rule11 {
    public static void main(String[] args) {
//java finally block is executing if you won't handle the exception
        //it is not dependent the try and catch block
        try{
            System.out.println(10/0);
        }finally {
            System.out.println("I am finally block");
        }
    }
}
