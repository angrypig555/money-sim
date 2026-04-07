package dev.brny;
import java.util.Objects;
import java.util.Scanner;

import static dev.brny.Account.verify;
import static dev.brny.Account.initialize;

public class Main {

    public static void main(String[] args) {
    System.out.println("Welcome to money unlimited ltd");
    initialize();
    Scanner scan = new Scanner(System.in);
    System.out.print("login or register: ");
    String option = scan.nextLine();
    if (Objects.equals(option, "login")) {
        System.out.print("Enter username: ");
        String user = scan.nextLine();
        System.out.print("Enter password: ");
        String pass = scan.nextLine();
        if (verify(user, pass)) {
            System.out.println("Login succesful");
        } else {
            System.out.println("Login failed");
        }
    } else if (Objects.equals(option, "register")) {
        System.out.println("Enter username");
    }
    }
}