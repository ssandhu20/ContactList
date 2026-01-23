import java.util.ArrayList;
import java.util.Scanner;

public class ContactList {
    private ArrayList<Person> contacts;

    public ContactList() {
        contacts = new ArrayList<Person>();
    }

    public ArrayList<Person> getContacts() {
        return contacts;
    }

    public void addContact(Person contact) {
        contacts.add(contact);
        System.out.println("Contact added successfully!");
    }

    public void printContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts in the list.");
            return;
        }
        System.out.println("\n   Contact List   ");
        for (Person contact : contacts) {
            System.out.println(contact.toString());
        }
        System.out.println();
    }

    public void sort(int sortBy) {
        bubbleSort(sortBy);
        System.out.println("Contacts sorted successfully");
    }

    private void bubbleSort(int sortBy) {
        int n = contacts.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                Person current = contacts.get(j);
                Person next = contacts.get(j + 1);
                boolean swap = false;
                String str1 = "";
                String str2 = "";

                if (sortBy == 0) {
                    str1 = current.getFirstName().toLowerCase();
                    str2 = next.getFirstName().toLowerCase();
                } else if (sortBy == 1) {
                    str1 = current.getLastName().toLowerCase();
                    str2 = next.getLastName().toLowerCase();
                } else if (sortBy == 2) {
                    str1 = current.getPhoneNumber();
                    str2 = next.getPhoneNumber();
                }

                int minLength = str1.length();
                if (str2.length() < minLength) {
                    minLength = str2.length();
                }

                for (int k = 0; k < minLength; k++) {
                    if (str1.charAt(k) > str2.charAt(k)) {
                        swap = true;
                        break;
                    } else if (str1.charAt(k) < str2.charAt(k)) {
                        swap = false;
                        break;
                    }
                }

                if (str1.length() > str2.length()) {
                    boolean isPrefix = true;
                    for (int k = 0; k < str2.length(); k++) {
                        if (str1.charAt(k) != str2.charAt(k)) {
                            isPrefix = false;
                            break;
                        }
                    }
                    if (isPrefix) {
                        swap = true;
                    }
                }

                if (swap) {
                    Person temp = contacts.get(j);
                    contacts.set(j, contacts.get(j + 1));
                    contacts.set(j + 1, temp);
                }
            }
        }
    }

    public void listStudents() {
        System.out.println("\n   Students Only");
        boolean found = false;
        for (Person contact : contacts) {
            if (contact instanceof Student) {
                System.out.println(contact.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students in the list.");
        }
        System.out.println();
    }

    public Person searchByFirstName(String firstName) {
        for (Person contact : contacts) {
            if (contact.getFirstName().equalsIgnoreCase(firstName)) {
                return contact;
            }
        }
        return null;
    }

    public Person searchByLastName(String lastName) {
        for (Person contact : contacts) {
            if (contact.getLastName().equalsIgnoreCase(lastName)) {
                return contact;
            }
        }
        return null;
    }

    public Person searchByPhoneNumber(String phoneNumber) {
        for (Person contact : contacts) {
            if (contact.getPhoneNumber().equals(phoneNumber)) {
                return contact;
            }
        }
        return null;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("=== Contact List Menu ===");
            System.out.println("0. Exit");
            System.out.println("1. Add Contact");
            System.out.println("2. Print All Contacts");
            System.out.println("3. Search by First Name");
            System.out.println("4. Search by Last Name");
            System.out.println("5. Search by Phone Number");
            System.out.println("6. List Students Only");
            System.out.println("7. Sort Contacts");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 0:
                    System.out.println("Exiting...");
                    break;
                case 1:
                    addContactMenu(scanner);
                    break;
                case 2:
                    printContacts();
                    break;
                case 3:
                    searchByFirstNameMenu(scanner);
                    break;
                case 4:
                    searchByLastNameMenu(scanner);
                    break;
                case 5:
                    searchByPhoneNumberMenu(scanner);
                    break;
                case 6:
                    listStudents();
                    break;
                case 7:
                    sortMenu(scanner);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private void addContactMenu(Scanner scanner) {
        System.out.println("\n1. Add Student");
        System.out.println("2. Add UberDriver");
        System.out.print("Choose contact type: ");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Phone Number: ");
        String phoneNumber = scanner.nextLine();

        if (type == 1) {
            System.out.print("Grade: ");
            int grade = scanner.nextInt();
            scanner.nextLine();
            addContact(new Student(firstName, lastName, phoneNumber, grade));
        } else if (type == 2) {
            System.out.print("Car: ");
            String car = scanner.nextLine();
            addContact(new UberDriver(firstName, lastName, phoneNumber, car));
        } else {
            System.out.println("Invalid type.");
        }
        System.out.println();
    }

    private void searchByFirstNameMenu(Scanner scanner) {
        System.out.print("Enter first name to search: ");
        String firstName = scanner.nextLine();
        Person result = searchByFirstName(firstName);
        if (result != null) {
            System.out.println("Found: " + result.toString());
        } else {
            System.out.println(firstName + " is not in the list");
        }
        System.out.println();
    }

    private void searchByLastNameMenu(Scanner scanner) {
        System.out.print("Enter last name to search: ");
        String lastName = scanner.nextLine();
        Person result = searchByLastName(lastName);
        if (result != null) {
            System.out.println("Found: " + result.toString());
        } else {
            System.out.println(lastName + " is not in the list");
        }
        System.out.println();
    }

    private void searchByPhoneNumberMenu(Scanner scanner) {
        System.out.print("Enter phone number to search: ");
        String phoneNumber = scanner.nextLine();
        Person result = searchByPhoneNumber(phoneNumber);
        if (result != null) {
            System.out.println("Found: " + result.toString());
        } else {
            System.out.println(phoneNumber + " is not in the list");
        }
        System.out.println();
    }

    private void sortMenu(Scanner scanner) {
        System.out.println("\n0. By First Name");
        System.out.println("1. By Last Name");
        System.out.println("2. By Phone Number");
        System.out.print("Enter sort option: ");
        int sortBy = scanner.nextInt();
        scanner.nextLine();
        sort(sortBy);
        System.out.println();
    }
}
