package foor_loops_Problems;

public class printthelargenumberinarray

{
    public static void main(String[] args) {
        int a[]={10, 25, 308, 5, 99};
        int largeheight=0;
        for(int i=0;i<a.length;i++){
            if(largeheight<a[i]){
              largeheight=a[i];
            }

        }
        System.out.println(largeheight);
    }
}
