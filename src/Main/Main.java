package Main;

import config.dbConnect;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        dbConnect con = new dbConnect(); 
        Scanner sc = new Scanner(System.in);
        int choice;
        char cont;

        do {
            System.out.println("\n===== LAUNDRY SHOP MANAGEMENT SYSTEM =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    login(sc, con);
                    break;
                case 2:
                    register(sc, con);
       
               break;
                case 3:
                    System.out.println("Exiting system...");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }

            System.out.print("Do you want to continue? (Y/N): ");
            cont = sc.next().charAt(0);
            sc.nextLine();
        } while (cont == 'Y' || cont == 'y');

        System.out.println("Thank you! Program ended.");
        sc.close();
    }

    public static void login(Scanner sc, dbConnect con) {
        System.out.print("Enter Email: ");
        String em = sc.nextLine();
        System.out.print("Enter Password: ");
        String pw = sc.nextLine();

        String hashpass = con.hashPassword(pw);
        String qry = "SELECT * FROM tbl_user WHERE U_email = ? AND U_pass = ?";
        List<Map<String, Object>> result = con.fetchRecords(qry, em, hashpass);

        if (result.isEmpty()) {
            System.out.println("INVALID CREDENTIALS");
            return;
        }

        Map<String, Object> user = result.get(0);
        String stat = user.get("U_status") == null ? "" : user.get("U_status").toString();
        String type = user.get("U_type") == null ? "" : user.get("U_type").toString();

        if (!stat.equalsIgnoreCase("Approved")) {
            System.out.println("Account is not approved. Contact Admin.");
            return;
        }

        System.out.println("\nLOGIN SUCCESS!");
        System.out.println("Welcome, " + user.get("U_name").toString() + " (" + type + ")!");

        if (type.equalsIgnoreCase("Admin")) {
            Admin admin = new Admin();
            admin.adminDashboard(sc, con);
        } else if (type.equalsIgnoreCase("Staff")) {
            Staff staff = new Staff();
            staff.staffDashboard(sc, con);
        } else {
            System.out.println("Unknown user type. Contact Admin.");
        }
    }

    public static void register(Scanner sc, dbConnect con) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        String qry;
        List<Map<String, Object>> result;
        while (true) {
            qry = "SELECT * FROM tbl_user WHERE U_email = ?";
            result = con.fetchRecords(qry, email);
            if (result.isEmpty()) break;
            System.out.print("Email already exists! Enter another: ");
            email = sc.nextLine();
        }

        System.out.print("Enter User Type (1 - Admin / 2 - Staff): ");
        int type = sc.nextInt();
        sc.nextLine();
        while (type > 2 || type < 1) {
            System.out.print("Invalid, choose between 1 & 2 only: ");
            type = sc.nextInt();
            sc.nextLine();
        }
        String tp = (type == 1) ? "Admin" : "Staff";

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();
        String hashedPassword = con.hashPassword(pass);

        String sql = "INSERT INTO tbl_user (U_name, U_email, U_type, U_status, U_pass) VALUES (?, ?, ?, ?, ?)";
        con.addRecord(sql, name, email, tp, "Pending", hashedPassword);
        System.out.println("Registration successful! Wait for admin approval.");
    }
}
