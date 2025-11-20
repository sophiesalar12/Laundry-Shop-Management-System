package Main;

import config.dbConnect;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Payment {

    public void viewPayments(dbConnect con) {
        String Query = "SELECT * FROM tbl_payment";
        String[] headers = {"Payment ID", "Order ID", "Amount Paid", "Payment Date"};
        String[] cols = {"P_id", "O_id", "amount_paid", "payment_date"};
        con.viewRecords(Query, headers, cols);
    }

    public void managePayments(Scanner sc, dbConnect con) {
        int choice;
        do {
            System.out.println("\n===== PAYMENT MANAGEMENT =====");
            System.out.println("1. Add Payment");
            System.out.println("2. View Payments");
            System.out.println("3. Update Payment");
            System.out.println("4. Delete Payment");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addPayment(sc, con);
                    break;
                case 2:
                    viewPayments(con);
                    break;
                case 3:
                    updatePayment(sc, con);
                    break;
                case 4:
                    deletePayment(sc, con);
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

    public void managePaymentsForStaff(Scanner sc, dbConnect con) {
        int choice;
        do {
            System.out.println("\n===== PAYMENT MANAGEMENT (STAFF) =====");
            System.out.println("1. Add Payment");
            System.out.println("2. View Payments");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addPayment(sc, con);
                    break;
                case 2:
                    viewPayments(con);
                    break;
                case 3:
                    System.out.println("Returning...");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (choice != 3);
    }

    public void addPayment(Scanner sc, dbConnect con) {
        System.out.println("\n--- AVAILABLE ORDERS ---");
        Order order = new Order();
        order.viewOrders(con);

        System.out.print("Enter Order ID : ");
        String oid = sc.nextLine();

        String qry = "SELECT total_amount FROM tbl_order WHERE O_id = ?";
        List<Map<String, Object>> res = con.fetchRecords(qry, oid);

        if (res.isEmpty() || res.get(0).get("total_amount") == null) {
            System.out.println("Order not found or has no total. Create order first.");
            return;
        }

        double total = Double.parseDouble(res.get(0).get("total_amount").toString());
        System.out.printf("Order total = %.2f\n", total);

        System.out.print("Enter amount paid: ");
        double amt = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter payment date (YYYY-MM-DD) or press Enter for today: ");
        String date = sc.nextLine();
        if (date.trim().isEmpty()) date = java.time.LocalDate.now().toString();


        String sql = "INSERT INTO tbl_payment (O_id, amount_paid, payment_date) VALUES (?, ?, ?)";
        con.addRecord(sql, oid, amt, date);


        List<Map<String, Object>> payRes = con.fetchRecords(
                "SELECT P_id FROM tbl_payment ORDER BY P_id DESC LIMIT 1"
        );
        String paymentId = payRes.get(0).get("P_id").toString();


        if (Math.abs(amt - total) < 0.01) {
            String upd = "UPDATE tbl_order SET status = ? WHERE O_id = ?";
            con.updateRecord(upd, "Completed", oid);
            System.out.println("Order marked as Completed (full payment).");
        }


        printReceipt(paymentId, oid, amt, total, date);
    }

    public void updatePayment(Scanner sc, dbConnect con) {
        viewPayments(con);
        System.out.print("Enter Payment ID to update: ");
        String pid = sc.nextLine();
        System.out.print("Enter new amount paid: ");
        double amt = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter new payment date (YYYY-MM-DD): ");
        String date = sc.nextLine();
        String upd = "UPDATE tbl_payment SET amount_paid = ?, payment_date = ? WHERE P_id = ?";
        con.updateRecord(upd, amt, date, pid);
    }

    public void deletePayment(Scanner sc, dbConnect con) {
        viewPayments(con);
        System.out.print("Enter Payment ID to delete: ");
        String pid = sc.nextLine();
        System.out.print("Confirm delete (Y/N): ");
        if (sc.nextLine().equalsIgnoreCase("Y")) {
            String del = "DELETE FROM tbl_payment WHERE P_id = ?";
            con.deleteRecord(del, pid);
        }
    }


    public void printReceipt(String paymentId, String orderId, double amount, double total, String date) {

        System.out.println("\n=======================================");
        System.out.println("              PAYMENT RECEIPT          ");
        System.out.println("=======================================");

        System.out.println("Receipt No.: " + paymentId);
        System.out.println("Order ID    : " + orderId);
        System.out.println("Total Amount: ₱" + String.format("%.2f", total));
        System.out.println("Amount Paid : ₱" + String.format("%.2f", amount));

        double change = amount - total;
        if (change < 0) change = 0;

        System.out.println("Change      : ₱" + String.format("%.2f", change));
        System.out.println("Payment Date: " + date);

        System.out.println("---------------------------------------");
        System.out.println("         THANK YOU !!    ");
        System.out.println("=======================================\n");
    }

}
