import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] id = new int[50];
        String[] name = new String[50];
        int count = 0;
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if (count < 50) {
                        System.out.print("Enter Student ID: ");
                        id[count] = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        name[count] = sc.nextLine();

                        count++;
                        System.out.println("Student Added Successfully!");
                    } else {
                        System.out.println("Student limit reached!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No students found.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println("ID: " + id[i]);
                            System.out.println("Name: " + name[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int search = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (id[i] == search) {
                            System.out.println("Student Found!");
                            System.out.println("Name: " + name[i]);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
