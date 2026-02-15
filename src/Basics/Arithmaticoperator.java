package Basics;

public class Arithmaticoperator {
    public static void main(String[] args) {
        //mulitple operator
        System.out.println(10/10);
        System.out.println(15 % 3);
        System.out.println(12*3);
        //arthimatic operator
        System.out.println(20-10);
        System.out.println(30+3);
        System.out.println("Arithmatic operator"+40+10);
        System.out.println(40+20+"Arithmatic operator"+40+10);
       int a=10;
       int b=++a;
       int c=a++;
       int d=c;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);

        //relation operator
        System.out.println(10<20);
        System.out.println(10>20);
        System.out.println(10.2<20);

        System.out.println(10<=20);
        System.out.println(10>=20);
        System.out.println("**************");
        //logocal operator
        // &&
        System.out.println(10>20 && 10>30);
        System.out.println(10>20 && 10>4);

        // ||
        System.out.println(10>20  || 10>30);
        System.out.println(10>20 || 10>4);
        System.out.println(20!=2);
    }
}
