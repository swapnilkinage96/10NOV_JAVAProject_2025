package ExceptionHandling.Rulesoftrycatch;

public class Rule10 {
    public static void main(String[] args) {
        //java finally blcok is executing when you will get an exception and you handle the exception
        try {
            System.out.println(10/0);
        }catch (ArithmeticException a){
            a.printStackTrace();
        }finally {
            System.out.println("Finally block");
        }
    }
}
