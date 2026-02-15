package ExceptionHandling.Rulesoftrycatch;

import java.rmi.StubNotFoundException;
import java.util.EmptyStackException;

public class Rule3 {
    //we can define the single try block and mutliple cathc block
    public static void main(String[] args) {
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            e.printStackTrace();
        } catch (NullPointerException s) {
            s.printStackTrace();
        } catch (EmptyStackException e) {
            e.printStackTrace();
        }
    }
}