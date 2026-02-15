package ExceptionHandling.CustomException;

public class Vote {
    public static void verifyage(int age) throws CustomExpection {
        if (age > 19) {
            System.out.println("Candidate eligible for vote");
        } else {

            throw new CustomExpection("Candiate age should be more than 18");
        }

    }

    public static void main(String[] args) throws CustomExpection {
        verifyage(17);
    }
}
