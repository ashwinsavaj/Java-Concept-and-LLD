package ashwin.lld.p03_strings;

/**
 * Whenever , An immutable string is attmepted to be modified then the string doesn't get modified
 * instead of brand new string is creaetd as show below.
 *
 * */
public class P08_ModifyImmutableString {
    public static void main(String[] args) {
        String s = "Ashwin";
        System.out.println(s);
        String s2 = s.concat("Savaj");
        System.out.println(s2);
        System.out.println(s);
    }
}
