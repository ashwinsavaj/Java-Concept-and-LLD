
package ashwin.lld.p01_oopl;

/**
 * P10 - Data Encapsulation (Controlled Access)
 *
 * Introduction:
 * Encapsulation provides controlled access to the data
 * members of a class by preventing direct access.
 *
 * Implementation:
 * 1. Declare data members as private.
 * 2. Provide public setter methods to modify data.
 * 3. Provide public getter methods to access data.
 * 4. Perform validation inside setter methods before
 *    updating the data members.
 *
 * Example:
 * The Book class contains a private pageNo variable.
 *
 * Direct access:
 * b.pageNo = 100;
 * Not allowed because pageNo is private.
 *
 * Controlled access:
 * b.setPageNo(100);
 * Allows updating pageNo after validation.
 *
 * Benefits:
 * 1. Data Security
 * 2. Controlled Access
 * 3. Data Validation
 * 4. Easy Maintenance
 *
 * @author Ashwin
 */
class Book {

    // Private data member
    private int pageNo;

    // Setter method with validation
    public void setPageNo(int x) {

        if (x > 0) {
            pageNo = x;
        } else {
            System.out.println("Invalid Input");
        }
    }

    // Getter method
    public int getPageNo() {
        return pageNo;
    }
}

/**
 * Main class demonstrating controlled access
 * using Encapsulation.
 */
public class P10_ControlledAccess {

    public static void main(String[] args) {

        Book b = new Book();

        // Direct access is not allowed
        // b.pageNo = 100;

        // Controlled access using setter
        b.setPageNo(100);

        // Controlled access using getter
        System.out.println(b.getPageNo());

        // Trying to assign an invalid value
        b.setPageNo(-10);

        // Previous valid value remains unchanged
        System.out.println(b.getPageNo());
    }
}
