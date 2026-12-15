
package ashwin.lld.p02_arrays;

/**
 * P04 - Two Dimensional Jagged Array in Java
 *
 * Problem Statement:
 * Create a 2D jagged array to store student marks
 * across multiple schools, where each school can
 * have a different number of students.
 *
 * Explanation:
 * 1. A jagged array is a 2D array where each row
 *    can have a different number of columns.
 * 2. Each row can have a different size.
 * 3. Memory is allocated separately for each row.
 *
 * Array Declaration:
 * int[][] school = new int[3][];
 *
 * Here:
 * 3 represents the number of schools.
 * Each school can have a different number of students.
 *
 * Array Initialization:
 * school[0] = new int[3];
 * school[1] = new int[2];
 * school[2] = new int[4];
 *
 * This means:
 * First School  -> 3 students
 * Second School -> 2 students
 * Third School  -> 4 students
 *
 * Array Access:
 * school[schoolIndex][studentIndex]
 *
 * Examples:
 * school[1][1] = 99;
 * Stores 99 at the second student's position
 * in the second school.
 *
 * school[2][2] = 50;
 * Stores 50 at the third student's position
 * in the third school.
 *
 * Key Concepts:
 * 1. Jagged array declaration and initialization.
 * 2. Different row sizes.
 * 3. Accessing elements using row and column indexes.
 * 4. Default integer value is 0.
 * 5. Each row has its own length.
 *
 * @author Ashwin
 */
public class P04_2DJaggedArray {

    public static void main(String[] args) {

        // Declare a jagged array with 3 rows
        int[][] school = new int[3][];

        // Initialize each row with a different size
        school[0] = new int[3];
        school[1] = new int[2];
        school[2] = new int[4];

        // Assign marks to specific students
        school[1][1] = 99;
        school[2][2] = 50;

        // Traverse the jagged array
        for (int row = 0; row < school.length; row++) {

            for (int col = 0; col < school[row].length; col++) {

                System.out.print(school[row][col] + " ");
            }

            System.out.println();
        }
    }
}
