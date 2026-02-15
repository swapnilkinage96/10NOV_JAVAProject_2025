package Basics;

public class PrivateAccessModifier {
    private int a=10;//private variable
    private  void m3(){  //private method
        System.out.println("m3");
    }


    public static void main(String[] args) {
        PrivateAccessModifier c=new PrivateAccessModifier();
        System.out.println(c.a);
        c.m3();
    }
}
