import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Hostel hostel = new Hostel();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Hostel Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Room No: ");
                    int room = sc.nextInt();

                    Student s = new Student(id, name, course, room);
                    hostel.addStudent(s);
                    break;

                case 2:
                    hostel.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    hostel.searchStudent(searchId);
                    break;

                case 4:
                    System.out.println("Thank you! Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
