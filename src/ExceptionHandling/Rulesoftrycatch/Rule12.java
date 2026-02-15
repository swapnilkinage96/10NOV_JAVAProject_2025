package ExceptionHandling.Rulesoftrycatch;

public class Rule12 {
    public static void main(String[] args) {
        try {
            System.out.println(10/10);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            System.out.println("4 12 finally blcok");
        }
    }
}
