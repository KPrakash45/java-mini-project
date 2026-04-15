import java.util.*;

class Contact {
    String name;
    String phone;
    String email;
    String category;

    Contact(String name, String phone, String email, String category) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.category = category;
    }

    void display() {
        System.out.println("Name     : " + name);
        System.out.println("Phone    : " + phone);
        System.out.println("Email    : " + email);
        System.out.println("Category : " + category);
        System.out.println("-----------------------------");
    }
}

public class AddressBook {
    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== DIGITAL ADDRESS BOOK =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. View by Category");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    viewContacts();
                    break;
                case 3:
                    searchContact();
                    break;
                case 4:
                    viewByCategory();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    static void addContact() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Category (Family/Friends/Work): ");
        String category = sc.nextLine();

        contacts.add(new Contact(name, phone, email, category));
        System.out.println("Contact Added Successfully!");
    }

    static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        for (Contact c : contacts) {
            c.display();
        }
    }

    static void searchContact() {
        System.out.print("Enter name to search: ");
        String search = sc.nextLine();

        boolean found = false;

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(search)) {
                c.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found.");
        }
    }

    static void viewByCategory() {
        System.out.print("Enter category: ");
        String cat = sc.nextLine();

        boolean found = false;

        for (Contact c : contacts) {
            if (c.category.equalsIgnoreCase(cat)) {
                c.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No contacts in this category.");
        }
    }
}