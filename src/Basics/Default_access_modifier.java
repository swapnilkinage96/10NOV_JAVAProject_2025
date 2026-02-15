package Basics;

public class Default_access_modifier {
    int a=33;
    void m3(){
        System.out.println("m3");
    }
    public static void main(String[] args) {
        Default_access_modifier c=new Default_access_modifier();
        System.out.println(c.a);
        c.m3();
    }
}
