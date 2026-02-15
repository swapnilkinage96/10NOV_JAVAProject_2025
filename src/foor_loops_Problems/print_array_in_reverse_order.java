package foor_loops_Problems;

public class print_array_in_reverse_order {
   private static void m2(){
        int a[]={5, 10, 15, 20};
        for(int i=a.length-1;i>=0;i--){
            System.out.println(a[i]);
        }
    }
    public static void main(String[] args) {
       m2();
    }
}
