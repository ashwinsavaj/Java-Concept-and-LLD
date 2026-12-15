package ashwin.lld.p01_oopl;

/**
 * P03 - Value Type Assignment in Java
 * <p>
 * Demonstrates how primitive data types work during assignment.
 * <p>
 * When one primitive variable is assigned to another, Java copies
 * the actual value into the destination variable.
 * <p>
 * Both variables maintain independent copies of the value.
 * Modifying one variable does not affect the other.
 * <p>
 * Example:
 * int a = 4000;
 * int b = a;
 * <p>
 * Here, the value 4000 is copied from variable 'a' to variable 'b'.
 * <p>
 * Key Concepts:
 * 1. Primitive types store actual values.
 * 2. Assignment copies the value.
 * 3. Both variables are independent.
 * 4. Changes to one variable do not affect the other.
 * <p>
 * Java follows Pass-by-Value.
 *
 * @author Ashwin
 */
public class P03_ValueTypeAssignment {
    public static void main(String[] args) {
        int a = 4000;
        int b;
        b = a;
        System.out.println(a); //4000
        System.out.println(b); //4000
    }
}
