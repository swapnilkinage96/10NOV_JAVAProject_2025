package Basics;

public class Prefix_operator {
    public static void main(String[] args){ {

        //uniary operator
        //incremental post prefix operator
        /*
        incremental pre prefix operator  increment will happen then assignment is happen
        incremental post prefix always used with variable only
        we can not used with a number
        ipo always increase with only one
         */


        int a=20;
        int b=++a;
        int c=b;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
        {

            //decremental post prefix operator
        /*
        decremental pre prefix operator  decease  will happen then assignment is happen
        decremental post prefix always used with variable only
        we can not used with a number
        ipo always increase with only one
         */
        }
        int a=20;
        int b=--a;
        int c=b;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
