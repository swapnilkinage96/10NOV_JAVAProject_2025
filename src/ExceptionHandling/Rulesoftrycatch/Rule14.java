package ExceptionHandling.Rulesoftrycatch;

public class Rule14 {
    public static void main(String[] args) {


        //we cannot declare the multiple finally block
        try {
            System.exit(0);
        }catch (Exception e)
        {
            e.printStackTrace();
        }finally {
//            System.out.println("We are finally block");
//        }finally {
//            System.out.println("We are finally block");
//        }
    }
}}
