package ExceptionHandling.Rulesoftrycatch;

public class Rule6 {
    public static void main(String[] args) {
        //We cannot define the parenet exception at top other exception at below
        try {
            System.out.println(10 / 0);
        } catch (Exception e) {
            e.printStackTrace();
//        } catch (ArithmeticException a) {
//            System.out.println("Arithmatic exception");
//        } catch (NullPointerException a) {
//            System.out.println("Null exception");
//        } catch (ArrayStoreException a) {
//            System.out.println("Arraystorexception");
//
//        }
    }
}}
