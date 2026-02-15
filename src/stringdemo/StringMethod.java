package stringdemo;

public class StringMethod {
    public static void main(String[] args) {

        String s1="SWAPNILA";
        String  s2="SWAPNIL";
        //length()
        System.out.println(s1.length());
        System.out.println(s1.charAt(2));//index always start with 0
        //System.out.println(s1.charAt(10));
        //compare to method
        System.out.println(s1.compareTo(s2));
        String s3="SSharda";
        String s4="Shardaa";
        System.out.println(s3.compareTo(s4));
        //concate method
        System.out.println(s2.concat(s3));
        //toUppercase(),tolowercase
        System.out.println(s1.toUpperCase());
        System.out.println(s2.toLowerCase());

        //trim()
        String demo="             Capgemini       ";
        System.out.println("Before trim ");
        System.out.println(demo);
        System.out.println("After trim");
        System.out.println(demo.trim());
        // St
        String b1="Nikhil";
        String b2="nikhil";
        System.out.println(b1.equalsIgnoreCase(b2));

    }
}
