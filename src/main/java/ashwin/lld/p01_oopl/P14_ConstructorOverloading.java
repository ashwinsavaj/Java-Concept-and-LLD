package ashwin.lld.p01_oopl;

public class P14_ConstructorOverloading {
    public static void main(String[] args) {
        Employee employee1 = new Employee(2L, "Hiral", 100000);
        System.out.println(employee1.getId());
        System.out.println(employee1.getName());
        System.out.println(employee1.getSalary());

        Employee employee2 = new Employee();
        System.out.println(employee2.getId());
        System.out.println(employee2.getName());
        System.out.println(employee2.getSalary());
    }
}

class Employee {
    private Long id;
    private String name;
    private double salary;

    public Employee() {
        super(); // not require to write this line. compiler will do it.
        id = 3L;
        name = "Ashwin";
        salary = 28000.45;
    }

    public Employee(Long id, String name, double salary) {
        super(); // not require to write this line. compiler will do it.
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

}
