
package ashwin.lld.p03_strings;

/**
 * P01 - Creating Strings in Java
 *
 * Introduction:
 * String is a predefined class in Java used to store
 * a sequence of characters.
 *
 * Strings can be created in multiple ways:
 *
 * 1. Using String Literal:
 *    String s1 = "ASHWIN";
 *
 *    - Creates or reuses a String object from the String Pool.
 *    - If the same literal already exists in the pool,
 *      Java reuses that object.
 *
 * 2. Using new Keyword:
 *    String s2 = new String("ASHWIN");
 *
 *    - Explicitly creates a new String object in Heap memory.
 *    - The literal "ASHWIN" can also exist in the String Pool.
 *
 * 3. Using Character Array:
 *    char[] chars = {'A','S','H','W','I','N'};
 *    String s3 = new String(chars);
 *
 *    - Creates a String from an existing character array.
 *
 * Important Points:
 * 1. String is an immutable class in Java.
 * 2. Once a String object is created, its content cannot
 *    be modified.
 * 3. String literals are stored in the String Pool.
 * 4. The new keyword explicitly creates a new String object.
 *
 * @author Ashwin
 */
public class P01_CreatingString {

    public static void main(String[] args) {

        // 1. Creating String using String Literal
        String s1 = "ASHWIN";

        // 2. Creating String using new Keyword
        String s2 = new String("ASHWIN");

        // 3. Creating String using Character Array
        char[] chars = {'A', 'S', 'H', 'W', 'I', 'N'};
        String s3 = new String(chars);

        // Printing all three Strings
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }
}
