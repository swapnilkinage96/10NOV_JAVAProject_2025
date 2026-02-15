package ExceptionHandling;

public class UncheckException {
    //whenever not check by complier and get exception at runtime that we called as unchecked exception

    public static void main(String[] args) {
    String s=null;
        System.out.println(s.length());
    }
}
