
package ashwin.lld.p02_arrays;

/**
 * P03 - Three Dimensional Array in Java
 *
 * Problem Statement:
 * Create a 3D array to store student marks across
 * multiple schools, where each school contains
 * multiple classrooms and each classroom contains
 * multiple students.
 *
 * Explanation:
 * 1. First Dimension represents Schools.
 * 2. Second Dimension represents Classrooms.
 * 3. Third Dimension represents Students.
 *
 * Array Declaration:
 * int[][][] school = new int[3][4][5];
 *
 * Here:
 * 3 represents the number of schools.
 * 4 represents the number of classrooms in each school.
 * 5 represents the number of students in each classroom.
 *
 * Array Access:
 * school[schoolIndex][classroomIndex][studentIndex]
 *
 * Example:
 * school[1][3][4] = 99;
 *
 * 1 -> Second School
 * 3 -> Fourth Classroom
 * 4 -> Fifth Student
 *
 * Key Concepts:
 * 1. 3D array declaration and initialization.
 * 2. Accessing elements using three indexes.
 * 3. Understanding multidimensional arrays.
 * 4. Traversing a 3D array using nested loops.
 * 5. Default integer value is 0.
 *
 * Total Elements = 3 * 4 * 5 = 60
 *
 * @author Ashwin
 */
public class P03_3DArray {

    public static void main(String[] args) {

        // 3 Schools, 4 Classrooms, 5 Students
        int[][][] school = new int[3][4][5];

        // Assign marks to specific students
        school[1][3][4] = 99;
        school[2][1][2] = 90;

        // Display assigned marks
        System.out.println(school[1][3][4]); // 99
        System.out.println(school[2][1][2]); // 90

        // Traverse the complete 3D array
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

