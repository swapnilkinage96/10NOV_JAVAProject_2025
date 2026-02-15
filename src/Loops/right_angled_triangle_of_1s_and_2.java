package Loops;

public class right_angled_triangle_of_1s_and_2 {
    public static void main(String[] args) {
/*
1
2 2
1 1 1
2 2 2 2
1 1 1 1 1

 */
        for (int i = 1; i <= 5; i++) {

            int num;
            // Odd row → print 1
            // Even row → print 2
            if (i % 2 == 1) {
                num = 1;
            } else {
                num = 2;
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
