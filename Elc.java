package Examples;

import java.util.Scanner;

public class Elc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Owner Name: ");
        String owner = sc.nextLine();

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Service Center Name: ");
        String center = sc.nextLine();

        System.out.print("Enter Service Category: ");
        String category = sc.nextLine();

        ServiceVehicle sv = new ServiceVehicle(owner, number, type, center, category);

        int option;

        do {
            System.out.println("--- MENU ---");
            System.out.println("1. Update Service Category");
            System.out.println("2. Update Service Center Name");
            System.out.println("3. View Vehicle Profile Details");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            option = sc.nextInt();
            sc.nextLine(); 

            switch (option) {
                case 1:
                    System.out.print("Enter new Service Category: ");
                    String newCategory = sc.nextLine();
                    sv.updateServiceCategory(newCategory);
                    break;

                case 2:
                    System.out.print("Enter new Service Center Name: ");
                    String newCenter = sc.nextLine();
                    sv.updateServiceCenter(newCenter);
                    break;

                case 3:
                    sv.displayFullProfile();
                    break;

                case 4:
                    System.out.println("Allsetmyyn....!!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (option != 4);

        sc.close();
    }
}