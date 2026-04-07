package dev.brny;
import java.util.Objects;
import java.util.Scanner;

import static dev.brny.Account.verify;
import static dev.brny.Account.initialize;
import static dev.brny.Account.register;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to money unlimited ltd");
        initialize();
        boolean logged_in = false;
        Scanner scan = new Scanner(System.in);
        while (!logged_in) {
            System.out.print("login or register: ");
            String option = scan.nextLine();
            if (Objects.equals(option, "login")) {
                System.out.print("Enter username: ");
                String user = scan.nextLine();
                System.out.print("Enter password: ");
                String pass = scan.nextLine();
                if (verify(user, pass)) {
                    System.out.println("Login succesful");
                    logged_in = true;
                } else {
                    System.err.println("Login failed");
                }
            } else if (Objects.equals(option, "register")) {
                System.out.print("Enter username: ");
                String user = scan.nextLine();
                System.out.print("Enter password: ");
                String pass = scan.nextLine();
                if (register(user, pass)) {
                    System.out.println("Registration successful");
                } else {
                    System.err.println("Registration failed");
                }
            }
        }
    }
}