package COnstructor;

public class parameterConstructor {
    int h = 98;

    public parameterConstructor(int x) {
        h = x;

    }

    public static void main(String[] args) {
        parameterConstructor bv = new parameterConstructor(500);
        parameterConstructor bv1 = new parameterConstructor(900);
        parameterConstructor bv2 = new parameterConstructor(700);
        System.out.println(bv.h);
        System.out.println(bv1.h);
        System.out.println(bv2.h);

    }
}
