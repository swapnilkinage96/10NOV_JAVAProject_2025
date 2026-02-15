package ExceptionHandling.Rulesoftrycatch;

public class Rule13 {
    public static void main(String[] args) {


        //if user getting fatal error either calling System.exit()
        try {
            System.exit(0);
        }catch (Exception e)
        {
            e.printStackTrace();
        }finally {
            System.out.println("We are finally block");
        }
    }
}