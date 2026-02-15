package Basics;

public class Twodimensionarray_optimize {
    public static void main(String[] args) {
        int[][] b = {{11, 12, 13}, {14, 15, 16}, {17, 18, 19}};
        for (int i = 0; i <= b.length - 1; i++) {
            for (int j = 0; j <= b.length - 1;j++) {

                System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }
    }
}
