
package ashwin.lld.p01_oopl;

/**
 * P08 - Method Overloading in Java
 * <p>
 * Method Overloading:
 * Method overloading is a feature in Java that allows
 * multiple methods to have the same name but different
 * parameter lists within the same class.
 * <p>
 * Methods can be overloaded by changing:
 * <p>
 * 1. Number of parameters.
 * 2. Data types of parameters.
 * 3. Order of parameters.
 * <p>
 * Important Points:
 * 1. Method overloading is an example of Compile-Time
 * Polymorphism (Static Polymorphism).
 * 2. The compiler decides which overloaded method
 * should be called based on the arguments.
 * 3. Changing only the return type does not achieve
 * method overloading.
 * 4. Type promotion can happen when an exact matching
 * method is not available.
 * <p>
 * <p>
 * NOTE : IN METHOD OVERLOADING, WE CANNOT CREATE MULTIPLE METHOD WITH THE SAME NAME, SAME NUMBERS OF PARAMETERS
 * ,SAME DATA TYPES OF PARAMETERS AND ALSO THE SAME ORDER OF DATA TYPES OF PARAMETER.
 *
 * @author Ashwin
 */
public class P08_MethodOverloading {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        float p = 10.5f;
        float q = 20.5f;

        double x = 100.5;
        double y = 200.5;
        double z = 300.5;

        Calculator cal = new Calculator();

        // Calls add(double, double, double)
        System.out.println(cal.add(p, q, 30.5f));

        // Calls add(int, int)
        System.out.println(cal.add(a, b));

        // Calls add(double, double, double)
        System.out.println(cal.add(x, y, z));
    }
}

/**
 * Calculator class demonstrating method overloading.
 * <p>
 * Multiple add() methods are defined with different
 * parameter combinations.
 */
class Calculator {

    // Addition of two integers
    int add(int x, int y) {
        return x + y;
    }

    // Addition of an integer and a float
    float add(int x, float y) {
        return x + y;
    }

    // Addition of two floats
    float add(float x, float y) {
        return x + y;
    }

    // Addition of a float and an integer
    float add(float x, int y) {
        return x + y;
    }

    // Addition of two doubles
    double add(double x, double y) {
        return x + y;
    }

    // Addition of three integers
    int add(int x, int y, int z) {
        return x + y + z;
    }

    // Addition of float, integer and double
    double add(float x, int y, double z) {
        return x + y + z;
    }

    // Addition of three doubles
    double add(double x, double y, double z) {
        return x + y + z;
    }
}
