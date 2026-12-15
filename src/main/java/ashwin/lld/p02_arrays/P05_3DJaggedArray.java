
package ashwin.lld.p02_arrays;

/**
 * P05 - Three Dimensional Jagged Array in Java
 *
 * Problem Statement:
 * Create a 3D jagged array to store student marks
 * across multiple schools, where each school can have
 * a different number of classrooms and each classroom
 * can have a different number of students.
 *
 * Explanation:
 * 1. A 3D jagged array is an array of 2D jagged arrays.
 * 2. First dimension represents Schools.
 * 3. Second dimension represents Classrooms.
 * 4. Third dimension represents Students.
 * 5. Each school can have a different number of classrooms.
 * 6. Each classroom can have a different number of students.
 *
 * Array Declaration:
 * int[][][] school = new int[3][][];
 *
 * Here:
 * 3 represents the number of schools.
 *
 * Array Initialization:
 * Each school is initialized with a different number
 * of classrooms, and each classroom can have a
 * different number of students.
 *
 * Array Access:
 * school[schoolIndex][classroomIndex][studentIndex]
 *
 * Key Concepts:
 * 1. 3D jagged array declaration and initialization.
 * 2. Different numbers of classrooms in each school.
 * 3. Different numbers of students in each classroom.
 * 4. Accessing elements using three indexes.
 * 5. Using nested loops to traverse a 3D jagged array.
 *
 * @author Ashwin
 */
public class P05_3DJaggedArray {

    public static void main(String[] args) {

        // Declare a 3D jagged array with 3 schools
        int[][][] school = new int[3][][];

        // First school has 2 classrooms
        school[0] = new int[2][];

        school[0][0] = new int[2];
        school[0][1] = new int[2];

        // Second school has 3 classrooms
        school[1] = new int[3][];

        school[1][0] = new int[3];
        school[1][1] = new int[2];
        school[1][2] = new int[4];

        // Third school has 2 classrooms
        school[2] = new int[2][];

        school[2][0] = new int[3];
        school[2][1] = new int[2];

        // Assign student marks
        school[0][0][1] = 99;
        school[1][2][3] = 90;
        school[2][0][2] = 50;

        // Traverse the 3D jagged array
        for (int i = 0; i < school.length; i++) {

            System.out.println("School: " + (i + 1));

            for (int j = 0; j < school[i].length; j++) {

                System.out.println("Classroom: " + (j + 1));

                for (int k = 0; k < school[i][j].length; k++) {

                    System.out.print(school[i][j][k] + " ");
                }

                System.out.println();
            }

            System.out.println();
        }
    }
}
