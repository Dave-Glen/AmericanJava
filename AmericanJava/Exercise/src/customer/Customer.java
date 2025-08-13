package customer;

import java.util.Scanner;

public class Customer {
    // Instance variables
    private String firstName;
    private String lastName;

    // Method to get full name from user input
    public String getFullName() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        firstName = scanner.nextLine();

        System.out.print("Enter your last name: ");
        lastName = scanner.nextLine();

        return firstName + " " + lastName;
    }

    // You can test the class in a main method
    public static void main(String[] args) {
        Customer customer = new Customer();
        String fullName = customer.getFullName();
        System.out.println("Full Name: " + fullName);
    }
}

