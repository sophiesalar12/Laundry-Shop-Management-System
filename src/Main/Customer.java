package Main;

import config.dbConnect;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Customer {


    public void viewCustomers(dbConnect con) {
        String Query = "SELECT * FROM tbl_customer";
        String[] headers = {"CID", "Name", "Phone"};
        String[] cols = {"C_id", "name", "phone"};
        con.viewRecords(Query, headers, cols);
    }

    
    public void manageCustomers(Scanner sc, dbConnect con) {
        int choice;
        do {
            System.out.println("\n===== CUSTOMER MANAGEMENT (ADMIN) =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    String sql = "INSERT INTO tbl_customer (name, phone) VALUES (?, ?)";
                    con.addRecord(sql, name, phone);
                    break;
                case 2:
                    viewCustomers(con);
                    break;
                case 3:
                    viewCustomers(con);
                    System.out.print("Enter Customer ID to update: ");
                    String cid = sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String nName = sc.nextLine();
                    System.out.print("Enter New Phone: ");
                    String nPhone = sc.nextLine();
                    String upd = "UPDATE tbl_customer SET name = ?, phone = ? WHERE C_id = ?";
                    con.updateRecord(upd, nName, nPhone, cid);
                    break;
                case 4:
                    viewCustomers(con);
                    System.out.print("Enter Customer ID to delete: ");
                    String del = sc.nextLine();
                    System.out.print("Confirm delete (Y/N): ");
                    String c = sc.nextLine();
                    if (c.equalsIgnoreCase("Y")) {
                        String dsql = "DELETE FROM tbl_customer WHERE C_id = ?";
                        con.deleteRecord(dsql, del);
                    }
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

    
    public void manageCustomersForStaff(Scanner sc, dbConnect con) {
        int choice;
        do {
            System.out.println("\n===== CUSTOMER MANAGEMENT (STAFF) =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    String sql = "INSERT INTO tbl_customer (name, phone) VALUES (?, ?)";
                    con.addRecord(sql,name, phone);
                    break;
                case 2:
                    viewCustomers(con);
                    break;
                case 3:
                    viewCustomers(con);
                    System.out.print("Enter Customer ID to update: ");
                    String cid = sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String nName = sc.nextLine();
                    System.out.print("Enter New Phone: ");
                    String nPhone = sc.nextLine();
                    String upd = "UPDATE tbl_customer SET name = ?, phone = ? WHERE C_id = ?";
                    con.updateRecord(upd, nName, nPhone, cid);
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
}