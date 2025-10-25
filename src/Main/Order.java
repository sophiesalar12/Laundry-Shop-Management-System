package Main;

import config.dbConnect;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Order {


    public void viewOrders(dbConnect con) {
        String Query = "SELECT * FROM tbl_order";
        String[] headers = {"Order ID", "Customer ID", "Service ID", "Weight", "Total", "Date", "Status"};
        String[] cols = {"O_id", "C_id", "S_id", "weight_kg", "total_amount", "order_date", "status"};
        con.viewRecords(Query, headers, cols);
    }

    private void viewCustomers(dbConnect con) {
        String Query = "SELECT * FROM tbl_customer";
        String[] headers = {"CID", "Name", "Phone"};
        String[] cols = {"C_id", "name", "phone"};
        con.viewRecords(Query, headers, cols);
    }

    private void viewServices(dbConnect con) {
        String Query = "SELECT * FROM tbl_services";
        String[] headers = {"ID", "Service Name", "Price/kg", "Description"};
        String[] cols = {"S_id", "S_name", "price_per_kg", "desc"};
        con.viewRecords(Query, headers, cols);
    }

    
    public void manageOrders(Scanner sc, dbConnect con) {
        int choice;
        do {
            System.out.println("\n===== ORDER MANAGEMENT =====");
            System.out.println("1. Add Order");
            System.out.println("2. View Orders");
            System.out.println("3. Update Status");
            System.out.println("4. Delete Order");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addOrder(sc, con);
                    break;
                case 2:
                    viewOrders(con);
                    break;
                case 3:
                    updateOrderStatus(sc, con);
                    break;
                case 4:
                    deleteOrder(sc, con);
                    break;
                case 5:
                    System.out.println("Returning...");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (choice != 5);
    }

    
    public void manageOrdersForStaff(Scanner sc, dbConnect con) {
        int choice;
        do {
            System.out.println("\n===== ORDER MANAGEMENT (STAFF) =====");
            System.out.println("1. Add Order");
            System.out.println("2. View Orders");
            System.out.println("3. Update Status");
            System.out.println("4. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addOrder(sc, con);
                    break;
                case 2:
                    viewOrders(con);
                    break;
                case 3:
                    updateOrderStatus(sc, con);
                    break;
                case 4:
                    System.out.println("Returning...");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (choice != 4);
    }

    public void addOrder(Scanner sc, dbConnect con) {
        System.out.println("\n--- Available Customers ---");
        viewCustomers(con);
        System.out.print("\nEnter Customer ID: ");
        String cid = sc.nextLine();
        
        System.out.println("\n--- Available Services ---");
        viewServices(con);
        System.out.print("\nEnter Service ID: ");
        String sid = sc.nextLine();
        
        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();
        sc.nextLine();

        
        String qry = "SELECT price_per_kg FROM tbl_services WHERE S_id = ?";
        List<Map<String, Object>> res = con.fetchRecords(qry, sid);
        if (res.isEmpty() || res.get(0).get("price_per_kg") == null) {
            System.out.println("Service not found. Please add service first.");
            return;
        }
        double priceKg = Double.parseDouble(res.get(0).get("price_per_kg").toString());
        double total = priceKg * weight;
        String date = java.time.LocalDate.now().toString();

        String sql = "INSERT INTO tbl_order (C_id, S_id, weight_kg, total_amount, order_date, status) VALUES (?, ?, ?, ?, ?, ?)";
        con.addRecord(sql, cid, sid, weight, total, date, "In Progress");
        System.out.printf("Order added. Total: %.2f\n", total);
    }

    public void updateOrderStatus(Scanner sc, dbConnect con) {
        viewOrders(con);
        System.out.print("Enter Order ID to update status: ");
        String uoid = sc.nextLine();
        System.out.print("Enter New Status (In Progress/Ready for Pickup/Completed): ");
        String stat = sc.nextLine();
        String upd = "UPDATE tbl_order SET status = ? WHERE O_id = ?";
        con.updateRecord(upd, stat, uoid);
    }

    public void deleteOrder(Scanner sc, dbConnect con) {
        viewOrders(con);
        System.out.print("Enter Order ID to delete: ");
        String delOid = sc.nextLine();
        System.out.print("Confirm delete (Y/N): ");
        if (sc.nextLine().equalsIgnoreCase("Y")) {
            String del = "DELETE FROM tbl_order WHERE O_id = ?";
            con.deleteRecord(del, delOid);
        }
    }
}