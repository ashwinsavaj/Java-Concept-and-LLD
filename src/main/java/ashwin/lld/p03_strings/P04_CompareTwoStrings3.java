
package ashwin.lld.p03_strings;

/**
 * P04 - Comparing Two Strings in Java
 *
 * Introduction:
 * In Java, Strings can be compared using:
 *
 * 1. == Operator:
 *    - Compares references of two String objects.
 *    - Checks whether both variables point to the same object.
 *
 * 2. equals() Method:
 *    - Compares the actual content of two String objects.
 *    - Checks whether both Strings contain the same characters.
 *
 * String Memory Management:
 *
 * 1. String Constant Pool:
 *    - A special area maintained inside Heap memory.
 *    - Stores String literals.
 *    - Identical literals can reuse the same pooled object.
 *
 * 2. Non-Constant Pool (Heap Memory):
 *    - Objects explicitly created using the new keyword
 *      are separate String objects in Heap memory.
 *    - Each new String() creates a new String object.
 *
 * Example:
 * String s1 = new String("Ashwin");
 * String s2 = new String("Ashwin");
 *
 * Here:
 * - Both s1 and s2 point to separate String objects
 *   in Heap memory.
 * - Both objects contain the same String content.
 *
 * Therefore:
 * s1 == s2       -> false
 * s1.equals(s2)  -> true
 *
 * Key Concepts:
 * 1. == compares object references.
 * 2. equals() compares String content.
 * 3. new String() creates a separate String object.
 * 4. Different objects can contain identical content.
 * 5. String objects are immutable.
 *
 * @author Ashwin
 */
public class P04_CompareTwoStrings3 {

    public static void main(String[] args) {

        // Create two separate String objects in Heap memory
        String s1 = new String("Ashwin");
        String s2 = new String("Ashwin");

        // Compare String references
        if (s1 == s2) {
            System.out.println("References are equal");
        } else {
            System.out.println("References are not equal");
        }

        // Compare String content
        if (s1.equals(s2)) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
    }
}
