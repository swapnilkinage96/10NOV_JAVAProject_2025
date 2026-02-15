package Basics;

public class OutSideClass {
    public static void main(String[] args) {
        StaticVariable sa=new StaticVariable();
        System.out.println(sa.c);
        System.out.println(StaticVariable.b);
        sa.t1();
        System.out.println(StaticVariable.d);
        Default_access_modifier c=new Default_access_modifier();
        System.out.println(c.a);
        c.m3();
    }
}
