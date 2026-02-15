package ExceptionHandling.Rulesoftrycatch;

public class Rule5 {
    public static void main(String[] args) {
        /// when we donot know which exception,we gett then we can directly define exception
String s=null;

        try {
            //System.out.println(100/0);
            System.out.println(s.length());
        }catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
