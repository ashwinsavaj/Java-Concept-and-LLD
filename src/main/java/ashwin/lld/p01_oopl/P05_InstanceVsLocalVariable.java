package ashwin.lld.p01_oopl;

/**
 * P05 - Instance Variable vs Local Variable
 * <p>
 * Instance Variables:
 * 1. Declared inside a class and outside methods.
 * 2. Associated with an object.
 * 3. Automatically initialized with default values.
 * 4. Can be accessed without explicit initialization.
 * 5. Object memory is eligible for garbage collection
 * when the object is no longer reachable.
 * <p>
 * Local Variables:
 * 1. Declared inside a method, constructor or block.
 * 2. Associated with method or block execution.
 * 3. Not automatically initialized with default values.
 * 4. Must be initialized before use.
 * 5. Scope ends when execution leaves the declaring block.
 *
 * @author Ashwin
 */
public class P05_InstanceVsLocalVariable {

    // Instance variables
    int age;
    String name;

    public void display() {

        // Local variables
        int salary = 35000;
        String company = "Techstar";

        System.out.println(age);
        System.out.println(name);

        System.out.println(salary);
        System.out.println(company);
    }

    public static void main(String[] args) {

        P05_InstanceVsLocalVariable obj =
                new P05_InstanceVsLocalVariable();

        obj.display();
    }
}