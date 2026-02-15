package stringdemo;

public class StringLiteral {
    public static void main(String[] args) {

        //string constant pool
        //it is immutable

        String s1 = "SWAPNIL";
        s1 = "SWA";
        String s2 = "SWAPNIL";
        s2 = "Harsha";
        System.out.println(s1);
        System.out.println(s1 == s2);//addresss compare
        System.out.println(s1.equals(s2));//compare the content of string

//String with New Keyword
        String n1 = new String("Pradip");
        String n2 = new String("Pradip");

        System.out.println(n1 == n2);
        System.out.println(n1.equals(n2));

        String t1="AMOL";
        String t2=new String("AMOL");
        System.out.println("*******************");
        System.out.println(t1==t2);
        System.out.println(t1.equals(t2));
    }
}
