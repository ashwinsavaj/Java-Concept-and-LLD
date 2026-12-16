package ashwin.lld.p01_oopl;

/***
 * - A constructor is a specialize a setter who's name is same as that of the class name and doesn't have return type.
 * - Constructor are called during object creation.
 * - The first line of constructor is automatically the 'super()' method called.
 *
 * **/
public class P12_ConstructorDefination {
    public static void main(String[] args) {

       // Product p = new Product() ; // since we have created parameterized constructor so compiler will not create this.
        /**
         * Initial value of this product object will be (0, null,0).
         * **/
        Product product = new Product(1,"Gaming Laptop",27000);
        System.out.println(product.getId());
        System.out.println(product.getName());
        System.out.println(product.getCost());

    }
}

class Product {  // extends object
    private int id;
    private String name;
    private int cost;

    public Product(int id, String name, int cost) {
        this.id = id;
        this.name = name;
        this.cost = cost;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }
}
