package ashwin.lld.p01_oopl;

/**
 * Within a class if the programmer doesn't provide in a single constructor then the java compiler would automatically
 * insert zero parameterized constructor into the class called as "Default Constructor".
 *
 * NOTE: EVEN IF A SINGLE CONSTRUCTOR IS PRESENT IN THE CLASS , THE JAVA COMPILER COULD NOT AUTOMATICALLY INSERT THE ZERO PARAMETERIZED DEFAULT CONSTRUCTOR
 * AS SHOWN IN P12 PROGRAM (line no 12).
 *
 *  -> TO RESOLVE THE ABOVE ISSUE, WE CAN PROVIDE ZERO PARAMETERIZED CONSTRUCTOR WITHIN THE CLASS.
 *  -> CREATING MULTIPLE CONSTRUCTOR WITHIN A CLASS , IT IS CALLED AS CONSTRUCTOR OVERLOADING (REFER P14).
 * **/
public class P13_DefaultConstructor {
    public static void main(String[] args) {
        User user = new User();
        System.out.println(user.getId()); // 0
        System.out.println(user.getEmail()); // null
        System.out.println(user.getUsername()); // null
    }
}

 class User {
    private Long id;
    private String username;
    private String email;


    public User() {  // this constructor is not required to create manually. Compiler will create it automatically.

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
