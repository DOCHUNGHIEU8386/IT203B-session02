import java.util.*;
import java.util.function.*;

interface IUserAccount {

    String getRole();

    default boolean checkAccess() {
        return "ADMIN".equals(getRole());
    }

    static boolean isStandardLength(String username) {
        return username != null && username.length() > 5;
    }
}

class User implements IUserAccount {

    private String username;
    private String email;
    private String role;
    private String status;

    public User() {}

    public User(String username, String email, String role, String status) {
        this.username = username;
        this.email = email;
        this.role = role;
        this.status = status;
    }

    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getStatus() { return status; }

    @Override
    public String getRole() { return role; }

    public String toString() {
        return username + " - " + email + " - " + role + " - " + status;
    }
}

class UserManagement {

    Supplier<User> createUser = User::new;

    Predicate<User> isActive = user -> "ACTIVE".equals(user.getStatus());

    Function<User,String> getEmail = User::getEmail;
}

public class btth {

    public static void main(String[] args) {

        UserManagement manager = new UserManagement();

        User user1 = new User("admin01","admin@gmail.com","ADMIN","ACTIVE");

        System.out.println(IUserAccount.isStandardLength(user1.getUsername()));

        System.out.println(manager.getEmail.apply(user1));

        System.out.println(manager.isActive.test(user1));

        List<User> users = new ArrayList<>();

        users.add(user1);
        users.add(new User("user02","user@gmail.com","USER","ACTIVE"));
        users.add(new User("guest03","guest@gmail.com","USER","INACTIVE"));
        users.add(new User("admin02","admin2@gmail.com","ADMIN","ACTIVE"));

        users.forEach(System.out::println);
    }
}