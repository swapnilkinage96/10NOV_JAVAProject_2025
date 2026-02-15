package Interface;

public class DemoImplemented implements x1, x2 {


    @Override
    public void abm() {
        System.out.println("abm");
    }
@Override
    public void ab() {
   x1.super.ab();
    x2.super.ab();
    }


    public static void main(String[] args) {
        DemoImplemented De = new DemoImplemented();
        {
            De.ab();
            De.ab();
            De.abm();
            x1.s1();
            x2.s1();
        }
    }

}

