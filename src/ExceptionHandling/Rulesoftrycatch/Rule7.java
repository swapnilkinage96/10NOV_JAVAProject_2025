package ExceptionHandling.Rulesoftrycatch;

public class Rule7 {
    public static void main(String[] args) {
        //Define child exception at top and parent exception at below
        try{
            System.out.println(10/0);
        }catch (NullPointerException n){
            System.out.println("Null exception");
            n.printStackTrace();
        }catch (ArithmeticException a){
            a.printStackTrace();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
