import java.sql.*;
public class StudentDAO {
    private static final String URL = "jdbc:sqlite:students.db";
    public void createTable() {
        try (Connection con = DriverManager.getConnection(URL);
             Statement stmt = con.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY," +
                    "name TEXT NOT NULL," +
                    "age INTEGER," +
                    "course TEXT)";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void insertStudent(int id, String name, int age, String course) {
        String sql = "INSERT INTO students(id, name, age, course) VALUES(?, ?, ?, ?)";
        try (Connection con = DriverManager.getConnection(URL);
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, course);
            ps.executeUpdate();
            System.out.println("Student inserted successfully");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void updateStudent(int id, String newCourse) {
        String sql = "UPDATE students SET course = ? WHERE id = ?";
        try (Connection con = DriverManager.getConnection(URL);
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newCourse);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Student updated successfully");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        dao.createTable();
        dao.insertStudent(1, "Priya", 21, "Java");
        dao.updateStudent(1, "Advanced Java");
    }
}