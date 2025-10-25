package Main;

import config.dbConnect;
import java.util.Scanner;

public class Staff {

    private Customer customer = new Customer();
    private Service service = new Service();
    private Order order = new Order();
    private Payment payment = new Payment();

    public void staffDashboard(Scanner sc, dbConnect con) {
        int staffChoice;
        do {
            System.out.println("\n===== STAFF DASHBOARD =====");
            System.out.println("1. Manage Customers");
            System.out.println("2. Manage Orders");
            System.out.println("3. Manage Payments");
            System.out.println("4. View Services");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");
            staffChoice = sc.nextInt();
            sc.nextLine();

            switch (staffChoice) {
                case 1:
                    customer.manageCustomersForStaff(sc, con); 
                    break;
                case 2:
                    order.manageOrdersForStaff(sc, con); 
                    break;
                case 3:
                    payment.managePaymentsForStaff(sc, con); 
                    break;
                case 4:
                    service.viewServices(con); 
                    break;
                case 5:
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (staffChoice != 5);
    }
}
