package dev.brny;
import java.util.ArrayList;
import java.util.Objects;

public class Account {
    private static ArrayList<String> users = new ArrayList<>();
    private static ArrayList<String> passwords = new ArrayList<>();
    private static ArrayList<Integer> funds = new ArrayList<>();
    public static void initialize() {
        users.add("John Doe");
        users.add("Foo Bar");
        passwords.add("foo");
        passwords.add("bar");
        funds.add(500);
        funds.add(67);
    }
    public static boolean register(String username, String pass) {
        int index = users.indexOf(username);
        if (index != -1) {
            System.err.println("User already exists");
            return false;
        }
        users.add(username);
        passwords.add(pass);
        funds.add(1);
        return true;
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
