package ExceptionHandling;

public class Needofexceptionhandling {
//Exception is abnormal condition
    //exception distrub the problem that why we need exception
    //it is unwanted and unexception of event which occur exceution of program
    //

    public static void main(String[] args) {
        System.out.println("Hello Amol");
        System.out.println("how are you");
try {
    System.out.println(10 / 0);
}catch (ArithmeticException a){
    a.printStackTrace();
}
        System.out.println("where are you from?");
        System.out.println("what is education");

    }
}
