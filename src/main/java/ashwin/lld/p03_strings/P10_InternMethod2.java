package ashwin.lld.p03_strings;

public class P10_InternMethod2 {

    /**
     * CASE 2: WHEN THE STRING BEING INTERN IS ALREDY PRESENT IN THE CONSTANT POOL (CP).
     * **/
    public static void main(String[] args) {
        String s1 = new String("RAMA");
        String s2 = s1.intern();
        String s3 = "RAMA";


        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        if(s2 ==s3){
            System.out.println("references are equals");
        } else {
            System.out.println("references are not equals");
        }
    }
}
