package ashwin.lld.p01_oopl;

/**
 * a++  => post incrementation => Uses the current value first, then increments by 1.
 * ++a => pre incrementation  => Increments by 1 first, then uses the updated value.
 * a-- => post decrementation => Uses the current value first, then decrements by 1.
 * --a => pre decrementation  => Decrements by 1 first, then uses the updated value.
 *
 *
 ***/
public class P02_Incrementation_Decrementation {
    public static void main(String[] args) {
        int a = 5;
        a++; //post incrementation
        System.out.println(a); // O/p : 6

        int b = 5;
        ++b; //pre incrementation
        System.out.println(b); // O/p : 6

        int a1 = 5;
        int b1 = ++a1;
        System.out.println(a1); // O/p :  a1= 6
        System.out.println(b1); // b1 =6

        int a2 = 5;
        int b2 = a1++;
        System.out.println(a2); // O/p :  a2= 6
        System.out.println(b2); // b2 =5

        int x = 5;
        int y;
        y = ++x + x++ + x++;
        System.out.println(x); // OP : x = 8
        System.out.println(y); // OP : y = 19

    }
}
