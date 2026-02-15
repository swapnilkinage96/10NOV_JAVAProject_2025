package ExceptionHandling.Rulesoftrycatch;

public class Rule1 {
    //1) we can handle the exception try and catch


    public static void main(String[] args) {
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException a) {
            a.printStackTrace();
        }
    }
}