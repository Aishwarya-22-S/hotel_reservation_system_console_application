import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Load existing data from file
        Customer.loadFromFile();

        int choice;

        do {
            System.out.println("\n=================================");
            System.out.println("   HOTEL MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    // ADD
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    Customer c = new Customer(id, name, phone, email);
                    c.save();
                    break;

                case 2:
                    // VIEW
                    Customer.loadFromFile();
                    Customer.displayAll();
                    break;

                case 3:
                    // UPDATE
                    System.out.print("Enter Customer ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();

                    Customer.update(updateId, newPhone);
                    break;

                case 4:
                    // DELETE
                    System.out.print("Enter Customer ID to delete: ");
                    int deleteId = sc.nextInt();

                    Customer.delete(deleteId);
                    break;

                case 5:
                    System.out.println("Exiting... Thank You!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
