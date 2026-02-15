package Loops;

public class print_a_1_2_alternating_triangle_pattern {
    public static void main(String[] args) {
/*
1
1 2
1 2 1
1 2 1 2
1 2 1 2 1
*/
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                if (j % 2 == 1) {
                    System.out.print("1 ");
                } else {
                    System.out.print("2 ");
                }
            }
            System.out.println();
        }

    }

}
