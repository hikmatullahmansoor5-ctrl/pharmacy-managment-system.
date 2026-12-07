
package pharmacy;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ResetUserPassword {

    public static void main(String[] args) {

        String username = "testuser";
        String newPassword = "Admin@123";

        String sql = """
            UPDATE USER_ACCOUNT
            SET PASSWORD_HASH = ?, IS_ACTIVE = 'Y'
            WHERE USERNAME = ?
        """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String hashedPassword =
                    PasswordUtil.hashPassword(newPassword);

            ps.setString(1, hashedPassword);
            ps.setString(2, username);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Password Reset Successful!");
                System.out.println("Username: " + username);
                System.out.println("New Password: " + newPassword);
            } else {
                System.out.println("User Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
