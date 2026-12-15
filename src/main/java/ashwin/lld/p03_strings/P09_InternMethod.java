package ashwin.lld.p03_strings;

/***
 * Intern method is used to takea copy of the string present in the none constant pool (NCP) and
 * shift it to the constaint pool (CP).
 * **/
public class P09_InternMethod {

    /**
     * CASE !: THE STRING BEING INTERN IS NOT PRESENT IN THE CONSTAINT POOL (CP).
     * **/
    public static void main(String[] args) {
        String s1 = new String("RAMA");
        String s2 = s1.intern();

        System.out.println(s1);
        System.out.println(s2);

        if(s1 ==s2){
            System.out.println("references are equals");
        } else {
            System.out.println("references are not equals");
        }
    }
}
