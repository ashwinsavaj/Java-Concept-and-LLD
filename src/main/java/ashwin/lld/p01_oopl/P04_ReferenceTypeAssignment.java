package ashwin.lld.p01_oopl;

/**
 * P04 - Reference Type Assignment in Java
 * <p>
 * Demonstrates how reference types behave during assignment.
 * <p>
 * When one reference variable is assigned to another,
 * Java copies the reference value, not the actual object.
 * <p>
 * Both reference variables point to the same object
 * in heap memory.
 * <p>
 * Modifying object properties using one reference
 * is reflected when accessing the object through
 * the other reference.
 * <p>
 * Example:
 * Fan fan2 = fan1;
 * <p>
 * Here, fan1 and fan2 refer to the same Fan object.
 * <p>
 * Key Concepts:
 * 1. Objects are created in heap memory.
 * 2. Reference variables hold object references.
 * 3. Assignment copies the reference value.
 * 4. Multiple references can point to the same object.
 * 5. Changes through one reference are visible
 * through other references to the same object.
 * <p>
 * Java always follows Pass-by-Value.
 * For objects, the reference value is copied.
 *
 * @author Ashwin
 */
public class P04_ReferenceTypeAssignment {
    public static void main(String[] args) {
        Fan fan1 = new Fan();
        fan1.brand = "Usha";
        fan1.NoOfBlades = 3;
        fan1.cost = 2000;
        System.out.println(fan1.brand);
        System.out.println(fan1.NoOfBlades);
        System.out.println(fan1.cost);

        Fan fan2 = new Fan();
        fan2 = fan1;
        fan2.brand = "Khaitan";
        fan2.NoOfBlades = 3;
        fan2.cost = 1500;
        System.out.println(fan2.brand);
        System.out.println(fan2.NoOfBlades);
        System.out.println(fan2.cost);
    }
}

/**
 * Fan class representing a fan object.
 */
class Fan {
    String brand;
    int NoOfBlades;
    int cost;
}