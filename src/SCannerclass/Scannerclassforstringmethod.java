package SCannerclass;

import java.util.Scanner;

public class Scannerclassforstringmethod {
    public static void stringone(String a, String b) {
        System.out.println(a + b);
    }
//    public  static  void Multiplication(int a,int b){
//        System.out.println(a+b);
//    }

    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);
        System.out.println("enter a first name");
        String a11=s1.nextLine();
        System.out.println("enter a second name");
       String a12=s1.nextLine();
       stringone(a11,a12);
    }
}
