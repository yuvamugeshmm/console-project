import java.sql.*;
import java.util.Scanner;

public class StudentApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    updateMarks();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void addStudent() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("INSERT INTO students VALUES(?,?,?)");

            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();

            System.out.print("Enter Name: ");
            String name = sc.next();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            ps.setInt(1, roll);
            ps.setString(2, name);
            ps.setInt(3, marks);

            ps.executeUpdate();
            System.out.println("Student Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("\nRoll  Name  Marks");
            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + "   " +
                        rs.getString(2) + "   " +
                        rs.getInt(3)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void updateMarks() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(
                            "UPDATE students SET marks=? WHERE roll_no=?");

            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();

            System.out.print("Enter New Marks: ");
            int marks = sc.nextInt();

            ps.setInt(1, marks);
            ps.setInt(2, roll);

            ps.executeUpdate();
            System.out.println("Marks Updated Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void deleteStudent() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(
                            "DELETE FROM students WHERE roll_no=?");

            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();

            ps.setInt(1, roll);
            ps.executeUpdate();
            System.out.println("Student Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
