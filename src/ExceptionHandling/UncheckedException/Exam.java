package ExceptionHandling.UncheckedException;

public class Exam {
    public  static  void verifyResult(int marks){
        if(marks>40){
            System.out.println("candidate is pass in exam");
        }else {

            throw new Result(("candidate is failed"));
        }
    }
    public static void main(String[] args) {
        verifyResult(35);
    }
}
