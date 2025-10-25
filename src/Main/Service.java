package Main;

import config.dbConnect;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Service {


    public void viewServices(dbConnect con) {
        String Query = "SELECT * FROM tbl_services";
        String[] headers = {"ID", "Service Name", "Price/kg", "Description"};
        String[] cols = {"S_id", "S_name", "price_per_kg", "desc"};
        con.viewRecords(Query, headers, cols);
    }

 
    public void manageServices(Scanner sc, dbConnect con) {
        int choice;
        do {
            System.out.println("\n===== SERVICE MANAGEMENT =====");
            System.out.println("1. Add Service");
            System.out.println("2. View Services");
            System.out.println("3. Update Service");
            System.out.println("4. Delete Service");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Service Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Price per kg: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();
                    String sql = "INSERT INTO tbl_services (S_name, price_per_kg, desc) VALUES (?, ?, ?)";
                    con.addRecord(sql, name, price, desc);
                    break;
                case 2:
                    viewServices(con);
                    break;
                case 3:
                    viewServices(con);
                    System.out.print("Enter Service ID to update: ");
                    String sid = sc.nextLine();
                    System.out.print("Enter New Service Name: ");
                    String nName = sc.nextLine();
                    System.out.print("Enter New Price per kg: ");
                    double nPrice = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter New Description: ");
                    String nDesc = sc.nextLine();
                    String upd = "UPDATE tbl_services SET S_name = ?, price_per_kg = ?, desc = ? WHERE S_id = ?";
                    con.updateRecord(upd, nName, nPrice, nDesc, sid);
                    break;
                case 4:
                    viewServices(con);
                    System.out.print("Enter Service ID to delete: ");
                    String delSid = sc.nextLine();
                    System.out.print("Confirm delete (Y/N): ");
                    String c = sc.nextLine();
                    if (c.equalsIgnoreCase("Y")) {
                        String del = "DELETE FROM tbl_services WHERE S_id = ?";
                        con.deleteRecord(del, delSid);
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
}