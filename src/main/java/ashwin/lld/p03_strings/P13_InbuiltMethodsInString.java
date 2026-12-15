
package ashwin.lld.p03_strings;

/**
 * P13 - Inbuilt Methods of String Class in Java
 *
 * Introduction:
 * Java String class provides several inbuilt methods
 * to perform operations on String objects.
 *
 * Important String Methods:
 *
 * 1. toUpperCase():
 *    Converts all characters into uppercase.
 *
 * 2. toLowerCase():
 *    Converts all characters into lowercase.
 *
 * 3. startsWith():
 *    Checks whether a String starts with the given prefix.
 *
 * 4. endsWith():
 *    Checks whether a String ends with the given suffix.
 *
 * 5. contains():
 *    Checks whether a String contains the specified sequence
 *    of characters.
 *
 * 6. indexOf():
 *    Returns the index of the first occurrence of a character
 *    or substring.
 *
 * 7. lastIndexOf():
 *    Returns the index of the last occurrence of a character
 *    or substring.
 *
 * 8. substring(beginIndex):
 *    Returns a substring starting from the given index
 *    up to the end of the String.
 *
 * 9. substring(beginIndex, endIndex):
 *    Returns a substring starting from beginIndex
 *    and ending before endIndex.
 *
 * Important Points:
 * 1. String indexing starts from 0.
 * 2. String methods are case-sensitive unless specified otherwise.
 * 3. substring() includes beginIndex but excludes endIndex.
 * 4. String objects are immutable.
 * 5. These methods return a new String or a result without
 *    modifying the original String.
 *
 * @author Ashwin
 */
public class P13_InbuiltMethodsInString {

    public static void main(String[] args) {

        String s = "Raja RAM Mohan Roy";

        // 1. Convert String into uppercase
        System.out.println(s.toUpperCase());

        // 2. Convert String into lowercase
        System.out.println(s.toLowerCase());

        // 3. Check whether String starts with given prefix
        System.out.println(s.startsWith("Raja"));

        // 4. Check whether String starts with another prefix
        System.out.println(s.startsWith("Roja"));

        // 5. Check whether String ends with given suffix
        System.out.println(s.endsWith("Roy"));

        // 6. Check whether String ends with another suffix
        System.out.println(s.endsWith("Toy"));

        // 7. Check whether String contains given characters
        System.out.println(s.contains("RAM"));

        // 8. Check whether String contains another sequence
        System.out.println(s.contains("Raj"));

        // 9. Find first occurrence of a character
        System.out.println(s.indexOf('R'));

        // 10. Find last occurrence of a character
        System.out.println(s.lastIndexOf('M'));

        // 11. Extract substring from index 7
        System.out.println(s.substring(7));

        // 12. Extract substring from index 7 to 11
        System.out.println(s.substring(7, 12));
    }
}
