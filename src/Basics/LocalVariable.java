package Basics;

public class LocalVariable {

    public void m1(){
        int c=12; //local variable apply final
        System.out.println(c);

    }

    public static void main(String[] args) {
     LocalVariable lv=new LocalVariable();
        //System.out.println(lv.c);
     lv.m1();

    }
}
