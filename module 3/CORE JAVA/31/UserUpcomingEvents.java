import java.sql.*;

public class UserUpcomingEvents {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/event_management";
        String user = "root";
        String password = "12345";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            String query =
                    "SELECT u.full_name, u.city, e.title AS event_name, " +
                    "e.start_date AS event_date, e.city AS location " +
                    "FROM Users u " +
                    "JOIN Registrations r ON u.user_id = r.user_id " +
                    "JOIN Events e ON r.event_id = e.event_id " +
                    "WHERE e.status = 'upcoming' " +
                    "ORDER BY e.start_date";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            System.out.println("User Upcoming Events");
            System.out.println("--------------------");
            while (rs.next()) {
                System.out.println(
                        rs.getString("full_name") + " | " +
                        rs.getString("city") + " | " +
                        rs.getString("event_name") + " | " +
                        rs.getTimestamp("event_date") + " | " +
                        rs.getString("location")
                );
            }
            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}