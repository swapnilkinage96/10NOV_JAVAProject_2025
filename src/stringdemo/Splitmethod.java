package stringdemo;

public class Splitmethod {
    public static void main(String[] args) {


        String name = "Swapnil Kinage";
        String[] all = name.split(" ");
        String[] all2=name.split("a");
        System.out.println(all2);
        for (String s : all) {
            System.out.println(s);
        }
        for (String s1 : all2) {
            System.out.println(s1);
        }
    }
}
