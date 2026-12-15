
package ashwin.lld.p03_strings;

/**
 * P03 - Comparing Two Strings in Java
 *
 * Introduction:
 * Java Strings can be compared using:
 *
 * 1. == Operator:
 *    - Compares object references.
 *    - Checks whether two variables point to the same object.
 *
 * 2. equals() Method:
 *    - Compares actual String content.
 *    - Checks whether both Strings contain the same characters.
 *
 * String Memory Management:
 *
 * 1. String Constant Pool:
 *    - A special area maintained by the JVM for String literals.
 *    - Identical String literals reuse the same pooled object.
 *    - Example: String x = "Ashwin";
 *
 * 2. Non-Constant Pool (Heap Memory):
 *    - Objects explicitly created using the new keyword
 *      are separate String objects in Heap memory.
 *    - Example: String y = new String("Ashwin");
 *    - Even if the same content exists in the String Pool,
 *      new String() creates a separate object.
 *
 * Example:
 * String x = "Ashwin";
 * String y = new String("Ashwin");
 *
 * Here:
 * - x points to the String Constant Pool object.
 * - y points to a separate String object in Heap memory.
 * - Both contain the same content but have different references.
 *
 * Therefore:
 * x == y       -> false
 * x.equals(y)  -> true
 *
 * Key Concepts:
 * 1. == compares references.
 * 2. equals() compares String content.
 * 3. String literals are stored in the String Constant Pool.
 * 4. new String() creates a separate Heap object.
 * 5. String objects are immutable.
 *
 * @author Ashwin
 */
public class P03_CompareTwoStrings2 {

    public static void main(String[] args) {

        // String Constant Pool
        String x = "Ashwin";

        // Separate String object in Heap Memory
        String y = new String("Ashwin");

        // Reference comparison
        if (x == y) {
            System.out.println("References are equal");
        } else {
            System.out.println("References are not equal");
        }

        // Content comparison
        if (x.equals(y)) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
    }
}
