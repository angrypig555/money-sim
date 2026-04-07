package dev.brny;
import java.util.ArrayList;
import java.util.Objects;

public class Account {
    private static ArrayList<String> users = new ArrayList<>();
    private static ArrayList<String> passwords = new ArrayList<>();
    public static void initialize() {
        users.add("John Doe");
        users.add("Foo Bar");
        passwords.add("foo");
        passwords.add("bar");
    }

    public static boolean verify(String username, String pass) {
        int index = users.indexOf(username);
        if (index != -1) {
            String passshouldbe = passwords.get(index);
            return Objects.equals(passshouldbe, pass);
        }
        return false;
    }
}
