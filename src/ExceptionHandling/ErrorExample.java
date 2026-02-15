package ExceptionHandling;

public class ErrorExample {
    public  void method(){
        System.out.println("method");
        method();
    }

    public static void main(String[] args) {
        ErrorExample ee=new ErrorExample();
        {
            ee.method();

        }
    }
}
