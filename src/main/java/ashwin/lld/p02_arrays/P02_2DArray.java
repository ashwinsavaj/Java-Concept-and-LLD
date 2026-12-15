
package ashwin.lld.p02_arrays;

/**
 * P02 - Two Dimensional Array in Java
 * <p>
 * Problem Statement:
 * Create a 2D array data structure to store the marks
 * of students present in three classrooms, where each
 * classroom has five students.
 * <p>
 * Explanation:
 * 1. A 2D array is an array of arrays.
 * 2. Rows represent classrooms.
 * 3. Columns represent students.
 * 4. Each cell stores the marks of a student.
 * <p>
 * Array Declaration:
 * int[][] school = new int[3][5];
 * <p>
 * Here:
 * 3 represents the number of classrooms (rows).
 * 5 represents the number of students (columns).
 * <p>
 * Array Initialization:
 * By default, all integer elements are initialized to 0.
 * <p>
 * Array Access:
 * school[row][column]
 * <p>
 * Example:
 * school[1][3] = 99;
 * Stores 99 marks for the 4th student in the 2nd classroom.
 * <p>
 * Key Concepts:
 * 1. 2D array declaration and initialization.
 * 2. Accessing elements using row and column indexes.
 * 3. Nested loops to traverse a 2D array.
 * 4. Array length to determine the number of rows and columns.
 *
 * @author Ashwin
 */
public class P02_2DArray {

    public static void main(String[] args) {

        // Create a 2D array with 3 rows and 5 columns
        int[][] school = new int[3][5];

        // Assign marks to specific students
        school[1][3] = 99;
        school[0][1] = 50;

        // Traverse the 2D array using nested loops
        for (int row = 0; row < school.length; row++) {

            for (int col = 0; col < school[0].length; col++) {

                System.out.print(school[row][col] + " ");
            }

            // Move to the next row
            System.out.println();
        }
    }
}
