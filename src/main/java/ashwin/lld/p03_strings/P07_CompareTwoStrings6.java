
package ashwin.lld.p03_strings;

/**
 * P07 - Comparing Two Strings in Java (String Concatenation)
 *
 * Introduction:
 * String concatenation is the process of combining two or
 * more Strings using the + operator.
 *
 * Example:
 * String s1 = "Ashwin";
 * String s2 = "Savaj";
 * String s3 = s1 + s2;
 *
 * String Memory Management:
 *
 * 1. String Concatenation:
 *    - The + operator combines two String values.
 *    - Each concatenation expression creates a new String
 *      result at runtime when it is not a compile-time constant.
 *
 * 2. Reference Comparison (==):
 *    - Compares the references of two String objects.
 *    - Checks whether both variables point to the same object.
 *
 * 3. Content Comparison (equals()):
 *    - Compares the actual content of two Strings.
 *    - Checks whether both Strings contain the same characters.
 *
 * Example:
 * String s3 = s1 + s2;
 * String s4 = s1 + s2;
 *
 * Here:
 * - Both concatenation expressions execute at runtime.
 * - s3 and s4 contain the same String content.
 * - They refer to separate String objects.
 *
 * Therefore:
 * s3 == s4       -> false
 * s3.equals(s4)  -> true
 *
 * Key Concepts:
 * 1. + operator is used for String concatenation.
 * 2. Runtime concatenation results are not automatically
 *    stored in the String Constant Pool.
 * 3. == compares references.
 * 4. equals() compares String content.
 *
 * @author Ashwin
 */
public class P07_CompareTwoStrings6 {

    public static void main(String[] args) {

        String s1 = "Ashwin";
        String s2 = "Savaj";

        // String concatenation
        String s3 = s1 + s2;
        String s4 = s1 + s2;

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
