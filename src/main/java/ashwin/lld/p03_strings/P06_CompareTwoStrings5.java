
package ashwin.lld.p03_strings;

/**
 * P06 - Comparing Two Strings in Java
 * (Compile-Time String Concatenation)
 *
 * Introduction:
 * String concatenation is the process of combining two
 * or more Strings using the + operator.
 *
 * Compile-Time Concatenation:
 * - When String literals are concatenated, the compiler
 *   evaluates the expression at compile time.
 * - The resulting String is stored in the String Constant Pool.
 * - Identical String literals reuse the same pooled object.
 *
 * Example:
 * String s3 = "Ashwin" + "Savaj";
 * String s4 = "Ashwin" + "Savaj";
 *
 * Here:
 * - Both expressions contain only String literals.
 * - The compiler evaluates both expressions at compile time.
 * - Both variables refer to the same pooled String object.
 *
 * Therefore:
 * s3 == s4       -> true
 * s3.equals(s4)  -> true
 *
 * Comparison Methods:
 *
 * 1. == Operator:
 *    Compares object references.
 *
 * 2. equals() Method:
 *    Compares actual String content.
 *
 * Key Concepts:
 * 1. String literals are stored in the String Constant Pool.
 * 2. Compile-time constant concatenation is evaluated
 *    by the compiler.
 * 3. Identical pooled Strings can share the same reference.
 * 4. == compares references.
 * 5. equals() compares String content.
 *
 * @author Ashwin
 */
public class P06_CompareTwoStrings5 {

    public static void main(String[] args) {

        String s1 = "Ashwin";
        String s2 = "Savaj";

        // Compile-time String concatenation
        String s3 = "Ashwin" + "Savaj";
        String s4 = "Ashwin" + "Savaj";

        // Compare String references
        if (s3 == s4) {
            System.out.println("References are equal");
        } else {
            System.out.println("References are not equal");
        }

        // Compare String content
        if (s3.equals(s4)) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
    }
}
