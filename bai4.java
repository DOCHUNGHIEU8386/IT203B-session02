import java.util.*;
import java.util.function.*;

class Account {

    private String username;

    public Account() {
        this.username = "defaultUser";
    }

    public Account(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

public class bai4 {

    public static void main(String[] args) {

        List<Account> users = Arrays.asList(
                new Account("An"),
                new Account("Binh"),
                new Account("Cuong")
        );

        List<String> usernames = users.stream()
                .map(Account::getUsername)
                .toList();

        usernames.forEach(System.out::println);

        Supplier<Account> createUser = Account::new;
        Account newUser = createUser.get();

        System.out.println(newUser.getUsername());
    }
}