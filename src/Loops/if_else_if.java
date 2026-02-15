package Loops;

public class if_else_if {
    public static void main(String[] args) {
        int marks = 50;
        if (marks >= 90 && marks <= 100) {
            System.out.println("exceleent");
        } else if (marks <= 89 && marks >= 80) {
            System.out.println("good");
        } else if (marks <= 79 && marks >= 60) {
            System.out.println("Average");
        } else if (marks <= 59 && marks >= 50) {
            System.out.println("mod average");
        } else if (marks < 49 && marks >= 35) {
            System.out.println("pass");
        }

    }
}
