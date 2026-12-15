
package ashwin.lld.p03_strings;

/**
 * P12 - StringBuffer and StringBuilder in Java
 *
 * Introduction:
 * StringBuffer and StringBuilder are mutable string classes
 * in Java. Their values can be modified after initialization.
 *
 * Unlike String, they do not create a new object for every
 * modification.
 *
 * STRINGBUFFER vs STRINGBUILDER:
 *
 * 1. Default Capacity:
 *    StringBuffer  -> 16
 *    StringBuilder -> 16
 *
 * 2. Mutability:
 *    Both StringBuffer and StringBuilder are mutable.
 *    Their contents can be modified after creation.
 *
 * 3. Thread Safety:
 *    StringBuffer  -> Thread-safe.
 *    StringBuilder -> Not thread-safe.
 *
 * 4. Synchronization:
 *    StringBuffer methods are synchronized.
 *    StringBuilder methods are not synchronized.
 *
 * 5. Performance:
 *    StringBuffer is generally slower due to synchronization.
 *    StringBuilder is generally faster because it does not
 *    use synchronization.
 *
 * 6. Usage:
 *    StringBuffer  -> Suitable when multiple threads share
 *                     and modify the same buffer.
 *    StringBuilder -> Suitable for single-threaded operations.
 *
 * CAPACITY:
 *
 * capacity() method returns the current allocated capacity
 * of the StringBuffer or StringBuilder.
 *
 * Default capacity = 16
 *
 * If the existing capacity is insufficient, Java increases
 * the capacity using the following formula:
 *
 * New Capacity = Old Capacity * 2 + 2
 *
 * Example:
 * New Capacity = 16 * 2 + 2
 *              = 34
 *
 * Key Concepts:
 * 1. String is immutable.
 * 2. StringBuffer is mutable and thread-safe.
 * 3. StringBuilder is mutable and not thread-safe.
 * 4. Both have a default capacity of 16.
 * 5. capacity() returns allocated capacity, not string length.
 *
 * @author Ashwin
 */
public class P12_StringBuffer {

    public static void main(String[] args) {

        // Creating StringBuilder
        StringBuilder builder = new StringBuilder("RAMA");

        System.out.println(builder);

        // Modifying existing StringBuilder
        builder.append("SITA");

        System.out.println(builder);

        // Print current capacity
        System.out.println(builder.capacity());

        // Creating StringBuffer
        StringBuffer buffer = new StringBuffer("RAMA");

        System.out.println(buffer);

        // Modifying existing StringBuffer
        buffer.append("SITA");

        System.out.println(buffer);

        // Print current capacity
        System.out.println(buffer.capacity());
    }
}
