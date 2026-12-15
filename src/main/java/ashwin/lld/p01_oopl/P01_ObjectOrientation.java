package ashwin.lld.p01_oopl;

/****
 * World is a collection of object.
 * In this world no objct is useless.
 * Every object is usefull.
 * No object exist in isolation. Objects are in constant interaction with each others.
 * Every object belongs to a type. Though, The types does not exist in reality, what exist in reality are the objects of types.
 * Every object has two parts. 1> State or  Properties and 2> Behaviour
 *
 * State :  can be handle using data types.
 * Behaviour: can be handled using Methods/Functions.
 */


public class P01_ObjectOrientation {

    /**
     *  Main() : main method is declared as a public so that it is visible of  operating system.
     *  static: main method is declared as a static so that it is accessible to the OS without creating an object.
     *
     *  Note 1: if main method is not declared as a public , we would get "Main method not found" error.
     *  Note 2: if main method is not declared as a static , we would get "Main method is not static" error.
     *
     *
     * **/
    public static void main(String[] args) {
        Dog d1 = new Dog(); // Object creation with using new keyword , d1 = reference name of Dog object.
        d1.eat();
        d1.bark();
        d1.sleep();

        Dog d2 = new Dog();
        d2.eat();
        d2.bark();
        d2.sleep();
    }
}

 class Dog {
    String name;
    String breed;
    int cost;

    void eat(){
        System.out.println("eat");
    }

    void bark(){
        System.out.println("bark");
    }

    void sleep(){
        System.out.println("sleep");
    }

}
