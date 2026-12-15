package ashwin.lld.p03_strings;

/***
 * compareTo() method to allows us to perform 3 ways comparison of string
 * 1. if strings are equals , it returns 0
 * 2. if 2nd string is greater than 1st string , it returns negative value (-ve).
 * 3. If 1st string is greater than 2nd string , it returns positive value (+ve).
 * ***/
public class P11_CompareTOMethod {
    public static void main(String[] args) {
        String s1 = "Ashwin";
        String s2 = "Ashwin";
        int res = s1.compareTo(s2);
        if(res ==0){
            System.out.println("strings are equals.");
        } else if (res > 0) {
            System.out.println("String 1 is greater than string 2");
        } else {
            System.out.println("String 2 is greater than string 1");
        }
    }
}
