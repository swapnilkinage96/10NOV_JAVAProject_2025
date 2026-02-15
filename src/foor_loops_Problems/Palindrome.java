package foor_loops_Problems;

public class Palindrome {
    public static void main(String[] args) {
        int num = 121;             // number to check
        int original = num;        // store original number
        int reverse = 0;

        for(; num > 0; num = num / 10){
            int digit = num % 10;          // get last digit
            reverse = reverse * 10 + digit; // add digit to reverse
        }

        if(original == reverse){
            System.out.println(original + " is a Palindrome");
        } else {
            System.out.println(original + " is NOT a Palindrome");
        }
    }}

