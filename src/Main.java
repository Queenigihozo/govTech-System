import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ApplicationManager manager = new ApplicationManager();

        manager.loadFromFile("applications.txt");

        int choice;

        do {
            System.out.println("\n===== GOVTECH SYSTEM =====");
            System.out.println("1. Add Application");
            System.out.println("2. Approve Application");
            System.out.println("3. Reject Application");
            System.out.println("4. Display All");
            System.out.println("5. Show Revenue");
            System.out.println("6. Generate Revenue Report");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Application ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Citizen Name: ");
                    String citizen = sc.nextLine();

                    System.out.println("Choose Service:");
                    System.out.println("1. Birth Certificate");
                    System.out.println("2. Marriage Service");
                    int serviceChoice = sc.nextInt();
                    sc.nextLine();

                    String service = serviceChoice == 1 ? "Birth Certificate" : "Marriage Service";

                    manager.addApplication(new ServiceApplication(id, citizen, service));
                    break;

                case 2:
                    System.out.print("Enter Application ID to approve: ");
                    manager.approveApplication(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Enter Application ID to reject: ");
                    manager.rejectApplication(sc.nextLine());
                    break;

                case 4:
                    manager.displayAll();
                    break;

                case 5:
                    System.out.println("Total Revenue: " + manager.calculateRevenue());
                    break;

                case 6:
                    manager.generateRevenueReport("revenue.txt");
                    break;

                case 7:
                    manager.saveToFile("applications.txt");
                    System.out.println("Applications saved. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}
