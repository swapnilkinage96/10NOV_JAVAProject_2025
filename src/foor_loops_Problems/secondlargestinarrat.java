package foor_loops_Problems;

public class secondlargestinarrat {
    public static void main(String[] args) {
        int a[] = {10, 25, 308, 5, 99};
        int larger = 0;
        int secondlarger = 0;

        for (int i = 0; i < a.length; i++) {

            if (a[i] > larger) {
                secondlarger = larger;
                larger = a[i];
            }
            else if (a[i] > secondlarger && a[i] != larger) {
                secondlarger = a[i];
            }
        }

        System.out.println("Second Largest Number: " + secondlarger);
    }
}
