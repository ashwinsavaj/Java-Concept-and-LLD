package ashwin.lld.p01_oopl;

public class P07_LocalVariableExample {
    public static void main(String[] args) {
        int a;
        float b;
        char c;
        boolean d;

        //  System.out.println(a); // compile time initialize error
        //  System.out.println(b); // compile time initialize error
        // System.out.println(c); // compile time initialize error
        // System.out.println(d);// compile time initialize error

        int a1 = 45;
        float b1 = 45.5f;
        char c1 = 'a';
        boolean d1 = true;

        System.out.println(a1); // 45
        System.out.println(b1); // 45.5f
        System.out.println(c1); // a
        System.out.println(d1); //true


    }
}
