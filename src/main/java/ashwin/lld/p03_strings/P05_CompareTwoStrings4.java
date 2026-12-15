
package ashwin.lld.p03_strings;

/**
 * P05 - Comparing Two Strings in Java
 *
 * Introduction:
 * Java provides different methods to compare String content.
 *
 * 1. equals() Method:
 *    - Compares the actual content of two Strings.
 *    - Comparison is case-sensitive.
 *    - Uppercase and lowercase characters are treated differently.
 *
 * 2. equalsIgnoreCase() Method:
 *    - Compares the actual content of two Strings.
 *    - Comparison is case-insensitive.
 *    - Ignores differences between uppercase and lowercase letters.
 *
 * Example:
 * String s1 = new String("ASHWIN");
 * String s2 = new String("Ashwin");
 *
 * Here:
 * - Both Strings contain the same characters.
 * - However, their character cases are different.
 *
 * Therefore:
 * s1.equals(s2)            -> false
 * s1.equalsIgnoreCase(s2)  -> true
 *
 * Key Concepts:
 * 1. equals() compares String content with case sensitivity.
 * 2. equalsIgnoreCase() compares String content without
 *    considering uppercase and lowercase differences.
 * 3. Both methods return a boolean value.
 * 4. Both methods compare content, not object references.
 *
 * @author Ashwin
 */
public class P05_CompareTwoStrings4 {

    public static void main(String[] args) {

        // Create two separate String objects in Heap memory
        String s1 = new String("ASHWIN");
        String s2 = new String("Ashwin");

        // Compare String content (Case-sensitive)
        if (s1.equals(s2)) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }

        // Compare String content (Case-insensitive)
        if (s1.equalsIgnoreCase(s2)) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
    }
}
