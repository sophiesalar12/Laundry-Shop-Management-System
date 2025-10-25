package Main;

import config.dbConnect;
import java.util.Scanner;

public class Admin {

    private Customer customer = new Customer();
    private Service service = new Service();
    private Order order = new Order();
    private Payment payment = new Payment();

    public void adminDashboard(Scanner sc, dbConnect con) {
        int adminChoice;
        do {
            System.out.println("\n===== ADMIN DASHBOARD =====");
            System.out.println("1. Approve User Accounts");
            System.out.println("2. Manage Customers");
            System.out.println("3. Manage Services");
            System.out.println("4. Manage Orders");
            System.out.println("5. Manage Payments");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");
            adminChoice = sc.nextInt();
            sc.nextLine();

            switch (adminChoice) {
                case 1:
                    approveUsers(con, sc);
                    break;
                case 2:
                    customer.manageCustomers(sc, con);
                    break;
                case 3:
                    service.manageServices(sc, con);
                    break;
                case 4:
                    order.manageOrders(sc, con);
                    break;
                case 5:
                    payment.managePayments(sc, con);
                    break;
                case 6:
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (adminChoice != 6);
    }

    public void approveUsers(dbConnect con, Scanner sc) {
        String query = "SELECT * FROM tbl_user";
        String[] headers = {"ID", "Name", "Email", "Type", "Status"};
        String[] cols = {"U_ID", "U_name", "U_email", "U_type", "U_status"};
        con.viewRecords(query, headers, cols);

        System.out.print("Enter User ID to Approve: ");
        int uid = sc.nextInt();
        sc.nextLine();
        String sql = "UPDATE tbl_user SET U_status = ? WHERE U_ID = ?";
        con.updateRecord(sql, "Approved", uid);
        System.out.println("User approved successfully!");
    }
}
