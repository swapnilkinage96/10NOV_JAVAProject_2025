package ExceptionHandling.Rulesoftrycatch;

public class Rule9 {
    public static void main(String[] args) {
        //you can use the java finally block with try and catch block

        try{
            System.out.println(10/0);
        }catch (ArithmeticException a){
            a.printStackTrace();
        }finally {
            System.out.println("I am finally block");
        }
    }
}
