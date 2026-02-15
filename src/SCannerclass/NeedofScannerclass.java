package SCannerclass;

import java.util.Scanner;

public class NeedofScannerclass {

    public  static  void addition(int a,int b){
        System.out.println(a+b);
    }
    public  static  void Multiplication(int a,int b){
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Please enter first no");
       int no1= sc.nextInt();
        System.out.println("Please enter second no");
        int no2=sc.nextInt();
        addition(no1,no2);
        Multiplication(no2,no1);
    }
}
