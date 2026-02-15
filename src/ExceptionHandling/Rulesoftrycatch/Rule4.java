package ExceptionHandling.Rulesoftrycatch;

public class Rule4 {
    public static void main(String[] args) {
    //Multiple statement in try block
        //try block will be terminate and our 3rd statement won't be executed
    try{
        System.out.println("good moring");
        System.out.println(10/0);
        System.out.println("how are you");
    }catch (ArithmeticException a){
        a.printStackTrace();
    }
}
}