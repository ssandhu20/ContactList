import java.util.ArrayList;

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

    public Person searchByFirstName(String firstName) {
        for (Person contact : contacts) {
            if (contact.getFirstName().equals(firstName)) {
                return contact;
            }
        }
        return null;
    }

    public Person searchByLastName(String lastName) {
        for (Person contact : contacts) {
            if (contact.getLastName().equals(lastName)) {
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