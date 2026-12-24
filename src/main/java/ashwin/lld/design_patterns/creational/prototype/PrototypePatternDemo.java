package ashwin.lld.design_patterns.creational.prototype;

import java.util.ArrayList;
import java.util.List;

public class PrototypePatternDemo {

    public static void main(String[] args) {

        // Create original employee
        Employee employee1 = new Employee(
                101,
                "Ashwin",
                "Engineering",
                3500000,
                "Surat"
        );

        employee1.addSkill("Java");
        employee1.addSkill("Spring Boot");
        employee1.addSkill("Microservices");

        System.out.println("Original Employee:");
        System.out.println(employee1);

        // Clone existing employee
        Employee employee2 = employee1.clone();

        // Modify cloned employee
        employee2.setId(102);
        employee2.setName("Rahul");

        System.out.println("\nCloned Employee:");
        System.out.println(employee2);

        // Verify separate objects
        System.out.println("\nSame Object: " +
                (employee1 == employee2));

        System.out.println("Same Skills List: " +
                (employee1.getSkills() == employee2.getSkills()));
    }
}

// Prototype Interface
interface Prototype<T> {
    T clone();
}

// Concrete Prototype
class Employee implements Prototype<Employee> {

    private int id;
    private String name;
    private String department;
    private double salary;
    private String address;
    private List<String> skills;

    public Employee(int id, String name,
                    String department, double salary,
                    String address) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.address = address;
        this.skills = new ArrayList<>();
    }

    // Copy constructor
    private Employee(Employee employee) {

        this.id = employee.id;
        this.name = employee.name;
        this.department = employee.department;
        this.salary = employee.salary;
        this.address = employee.address;

        // Deep copy of mutable list
        this.skills = new ArrayList<>(employee.skills);
    }

    // Prototype clone method
    @Override
    public Employee clone() {
        return new Employee(this);
    }

    public void addSkill(String skill) {
        skills.add(skill);
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {

        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", address='" + address + '\'' +
                ", skills=" + skills +
                '}';
    }
}

