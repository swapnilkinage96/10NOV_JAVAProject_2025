package stringdemo;

public class StringBufferexample {
    public static void main(String[] args) {

        //modified or changes is knowes as mutable string
        //
        String name = "swapnil";
        StringBuffer sb = new StringBuffer(name);
        //append
        System.out.println(sb.append("Kinage"));
        //insert
        System.out.println(sb.insert(2,"TEST"));
        //replace()
        System.out.println(sb.replace(1,3,"ABCcddd"));
        //Delete()
        System.out.println(sb.delete(1,5));

        //reverse
        System.out.println(sb.reverse());



    }
}
