package ashwin.lld.design_patterns.creational.builder;


public class BuilderPatternDemo {

    public static void main(String[] args) {

        Employee employee = new Employee.EmployeeBuilder(101, "Ashwin")
                .email("ashwin@gmail.com")
                .department("Engineering")
                .salary(3500000)
                .address("Surat, Gujarat")
                .experience(8)
                .build();

        System.out.println(employee);
    }
}

class Employee {

    private final int id;
    private final String name;
    private final String email;
    private final String department;
    private final double salary;
    private final String address;
    private final int experience;

    // Private constructor
    private Employee(EmployeeBuilder builder) {

        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.department = builder.department;
        this.salary = builder.salary;
        this.address = builder.address;
        this.experience = builder.experience;
    }

    // Static nested Builder class
    public static class EmployeeBuilder {

        // Mandatory fields
        private final int id;
        private final String name;

        // Optional fields
        private String email;
        private String department;
        private double salary;
        private String address;
        private int experience;

        public EmployeeBuilder(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public EmployeeBuilder email(String email) {
            this.email = email;
            return this;
        }

        public EmployeeBuilder department(String department) {
            this.department = department;
            return this;
        }

        public EmployeeBuilder salary(double salary) {
            this.salary = salary;
            return this;
        }

        public EmployeeBuilder address(String address) {
            this.address = address;
            return this;
        }

        public EmployeeBuilder experience(int experience) {
            this.experience = experience;
            return this;
        }

        // Build final object
        public Employee build() {
            return new Employee(this);
        }
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", address='" + address + '\'' +
                ", experience=" + experience +
                '}';
    }
}

