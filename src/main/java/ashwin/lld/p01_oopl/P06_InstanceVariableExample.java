package ashwin.lld.p01_oopl;

public class P06_InstanceVariableExample {
    public static void main(String[] args) {
        Dog d = new Dog();
        System.out.println(d.name); // null
        System.out.println(d.breed); // null
        System.out.println(d.cost); // 0
    }
}