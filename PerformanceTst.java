package Examples;

import java.util.Scanner;

public class PerformanceTst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        PerformanceEmployee emp = new PerformanceEmployee(name, id);

        int choice = 0;
        while (choice != 4) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add Sales");
            System.out.println("2. Recalculate Result");
            System.out.println("3. View Summary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number (1-4).");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Sales Amount: ");
                    try {
                        double sale = Double.parseDouble(sc.nextLine());
                        emp.addSales(sale);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Enter a valid numeric amount.");
                    }
                    break;
                case 2:
                    emp.calculatePerformance();
                    break;
                case 3:
                    emp.viewSummary();
                    break;
                case 4:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}