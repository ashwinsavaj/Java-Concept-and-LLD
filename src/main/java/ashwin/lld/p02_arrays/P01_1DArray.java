package ashwin.lld.p02_arrays;

import java.util.Arrays;

/***
 * Create an array in structure oto store the mark of 5 students.
 * **/
public class P01_1DArray {
    public static void main(String[] args) {
        int[] a = new int[5];
        a[3] = 99;
        a[2] = 50;

        System.out.println(Arrays.toString(a));
    }
}
