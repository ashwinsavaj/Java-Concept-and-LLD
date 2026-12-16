
package ashwin.lld.p01_oopl;

/**
 * P09 - Data Encapsulation in Java
 *
 * Introduction:
 * Encapsulation is an OOP concept that combines data members
 * and methods into a single unit (class).
 *
 * It provides controlled access to the data members of an object
 * instead of allowing direct access.
 *
 * Benefits of Encapsulation:
 * 1. Security
 * 2. Easy Maintenance
 * 3. Controlled access to data members.
 * 4. Data validation can be performed before updating values.
 *
 * Implementation:
 * 1. Declare data members as private.
 * 2. Provide public setter methods to modify data.
 * 3. Provide public getter methods to access data.
 *
 * Example:
 * The Dog class contains private variables:
 * name, breed and cost.
 *
 * Direct access to these variables is not allowed
 * outside the Dog class.
 *
 * Controlled access is provided through setter
 * and getter methods.
 *
 * @author Ashwin
 */
class Dog1 {

    // Private data members
    private String name;
    private String breed;
    private int cost;

    // Setter method to initialize data members
    public void setData(String x, String y, int z) {

        name = x;
        breed = y;
        cost = z;
    }

    // Getter method to access name
    public String getName() {
        return name;
    }

    // Getter method to access breed
    public String getBreed() {
        return breed;
    }

    // Getter method to access cost
    public int getCost() {
        return cost;
    }
}

/**
 * Main class demonstrating Data Encapsulation.
 */
public class P09_Encapsulation {

    public static void main(String[] args) {

        // Create Dog object
        Dog1 d = new Dog1();

        // Direct access is not allowed
        // d.name = "Lobo";
        // d.breed = "Bulldog";
        // d.cost = 90999;

        // Controlled access using setter method
        d.setData("Lobo", "Bulldog", 90999);

        // Access data using getter methods
        System.out.println(d.getName());
        System.out.println(d.getBreed());
        System.out.println(d.getCost());
    }
}
