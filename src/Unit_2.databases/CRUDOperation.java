package Unit_2.databases;

import java.sql.*;
import java.util.Scanner;

public class CRUDOperation {

    static final String URL = "jdbc:mysql://localhost:3306/adv_java";
    static final String USER = "root";
    static final String PASS = "";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // INSERT USER (ID AUTO-INCREMENT)
    public static void insertUser() {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "INSERT INTO user (username, email, fname, lname, address, password) VALUES (?, ?, ?, ?, ?, ?)",
                     Statement.RETURN_GENERATED_KEYS
             )) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter username: ");
            String username = sc.nextLine();

            System.out.print("Enter email: ");
            String email = sc.nextLine();

            System.out.print("Enter First Name: ");
            String fname = sc.nextLine();

            System.out.print("Enter Last Name: ");
            String lname = sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            pst.setString(1, username);
            pst.setString(2, email);
            pst.setString(3, fname);
            pst.setString(4, lname);
            pst.setString(5, address);
            pst.setString(6, password);

            pst.executeUpdate();

            // Fetch Auto-generated ID
            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                int generatedId = rs.getInt(1);
                System.out.println("✅ User Inserted Successfully! Generated ID: " + generatedId);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET USER BY ID
    public static void getUserByID() {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT * FROM user WHERE ID = ?"
             )) {

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter User ID to fetch: ");
            int id = sc.nextInt();

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- User Details ---");
                System.out.println("ID: " + rs.getInt("ID"));
                System.out.println("Username: " + rs.getString("username"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("First Name: " + rs.getString("fname"));
                System.out.println("Last Name: " + rs.getString("lname"));
                System.out.println("Address: " + rs.getString("address"));
                System.out.println("Password: " + rs.getString("password"));
            } else {
                System.out.println("❌ No User Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE USER
    public static void updateUser() {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "UPDATE user SET username=?, email=?, fname=?, lname=?, address=?, password=? WHERE ID=?"
             )) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter User ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("New Username: ");
            String username = sc.nextLine();

            System.out.print("New Email: ");
            String email = sc.nextLine();

            System.out.print("New First Name: ");
            String fname = sc.nextLine();

            System.out.print("New Last Name: ");
            String lname = sc.nextLine();

            System.out.print("New Address: ");
            String address = sc.nextLine();

            System.out.print("New Password: ");
            String password = sc.nextLine();

            pst.setString(1, username);
            pst.setString(2, email);
            pst.setString(3, fname);
            pst.setString(4, lname);
            pst.setString(5, address);
            pst.setString(6, password);
            pst.setInt(7, id);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("✅ User Updated Successfully!");
            else
                System.out.println("❌ User Not Found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE USER
    public static void deleteUser() {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "DELETE FROM user WHERE ID = ?"
             )) {

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter User ID to delete: ");
            int id = sc.nextInt();

            pst.setInt(1, id);
            int rows = pst.executeUpdate();

            if (rows > 0)
                System.out.println("🗑 User Deleted Successfully!");
            else
                System.out.println("❌ User Not Found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // COUNT USERS
    public static void countUsers() {
        try (Connection con = getConnection();
             Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM user");
            if (rs.next()) {
                System.out.println("👥 Total Users: " + rs.getInt(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // MAIN MENU
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- USER CRUD MENU ---");
            System.out.println("1. Insert User");
            System.out.println("2. Fetch User by ID");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. Count Total Users");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> insertUser();
                case 2 -> getUserByID();
                case 3 -> updateUser();
                case 4 -> deleteUser();
                case 5 -> countUsers();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
