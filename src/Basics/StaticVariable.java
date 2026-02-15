package Basics;

public class StaticVariable {
    int a = 8; //instance variable
    static int b = 9; //static variable
    int c = 90;
    static int d = 44;

    public static void main(String[] args) {
        //System.out.println(a);

        StaticVariable sv = new StaticVariable();
        //System.out.println(sv.c);
        sv.t1();
        System.out.println(b);
        t2();
    }

    static {
        System.out.println("hello world");
        System.out.println(60+30);
    }

    public void t1()//non static method
    {
        System.out.println("static method");
        System.out.println(a);//non static method we call static variable
        System.out.println(b);//non static method we call instance variable

    }

    public static void t2()//static method
    {
        // System.out.println(a);//non static variable not call into static method
        System.out.println(d);//static variable direct call into static method

    }
}
