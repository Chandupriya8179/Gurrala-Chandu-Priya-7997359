import java.sql.*;

public class Transaction {

    private static final String URL = "jdbc:mysql://localhost:3306/BankDB";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public void transferMoney(int fromAccount, int toAccount, double amount) {
        String debitQuery = "UPDATE accounts SET balance = balance - ? WHERE account_id = ? AND balance >= ?";
        String creditQuery = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            con.setAutoCommit(false);

            PreparedStatement debitStmt = con.prepareStatement(debitQuery);
            debitStmt.setDouble(1, amount);
            debitStmt.setInt(2, fromAccount);
            debitStmt.setDouble(3, amount);

            int debitRows = debitStmt.executeUpdate();

            PreparedStatement creditStmt = con.prepareStatement(creditQuery);
            creditStmt.setDouble(1, amount);
            creditStmt.setInt(2, toAccount);

            int creditRows = creditStmt.executeUpdate();

            if (debitRows > 0 && creditRows > 0) {
                con.commit();
                System.out.println("Transaction Successful");
            } else {
                con.rollback();
                System.out.println("Transaction Failed. Rolled Back");
            }

            debitStmt.close();
            creditStmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showAccounts() {
        String query = "SELECT * FROM accounts";

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\nAccount Details");
            System.out.println("ID\tName\tBalance");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("account_id") + "\t" +
                        rs.getString("account_holder") + "\t" +
                        rs.getDouble("balance"));
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        Transaction bank = new Transaction();

        System.out.println("Before Transaction");
        bank.showAccounts();

        bank.transferMoney(101, 102, 1000);

        System.out.println("\nAfter Transaction");
        bank.showAccounts();
    }
}