package foor_loops_Problems;

public class evennoinarray {
    public static void main(String[] args) {
//        int a[] = {2, 7, 8, 9, 10};
//        int count=0;
//        for (int i = 0; i < a.length; i++) {
//            if (a[i] % 2 == 0) {
//                count++;
//            }
//            System.out.println(i);
//        }
        int[] arr = {2, 7, 8, 9, 10};
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 == 0){
                count++;
            }
        }

        System.out.println("Even count = " + count);
    }
}
