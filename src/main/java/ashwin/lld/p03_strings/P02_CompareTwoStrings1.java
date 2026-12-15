
package ashwin.lld.p03_strings;

/**
 * P02 - Comparing Two Strings in Java
 *
 * Introduction:
 * In Java, two Strings can be compared using:
 *
 * 1. == Operator:
 *    - Compares the references of two String objects.
 *    - Checks whether both variables point to the same object.
 *
 * 2. equals() Method:
 *    - Compares the actual content of two String objects.
 *    - Checks whether both Strings contain the same characters.
 *
 * Example:
 * String x = "Ashwin";
 * String y = "Ashwin";
 *
 * Here:
 * - Both x and y refer to the same String object in the String Pool.
 * - Therefore, x == y returns true.
 * - x.equals(y) also returns true because their content is identical.
 *
 * Important Points:
 * 1. == is used for reference comparison.
 * 2. equals() is used for content comparison.
 * 3. String literals with identical content can share
 *    the same object in the String Pool.
 * 4. String is immutable in Java.
 *
 * @author Ashwin
 */
public class P02_CompareTwoStrings1 {

    public static void main(String[] args) {

        String x = "Ashwin";
        String y = "Ashwin";

        // Compare String references
        if (x == y) {
            System.out.println("References are equals");
        } else {
            System.out.println("References are not equals");
        }

        // Compare String content
        if (x.equals(y)) {
            System.out.println("Strings are equals");
        } else {
            System.out.println("Strings are not equals");
        }
    }
}
