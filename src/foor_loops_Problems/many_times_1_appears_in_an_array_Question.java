package foor_loops_Problems;

public class many_times_1_appears_in_an_array_Question {
    public static void main(String[] args) {
        int[] x={1, 2, 1, 3, 1};
        int count=0;
        for(int i=0;i<x.length;i++){

            if(x[i]==1){
             count++;
            }
        }
         System.out.println(count);
    }
}
