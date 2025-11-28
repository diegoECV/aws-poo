package vallegrande.edu.pe.service;

import vallegrande.edu.pe.database.DatabaseConnection;
import vallegrande.edu.pe.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {

    public User login(String email, String password) throws Exception {
        String sql = "SELECT * FROM users WHERE email = ? AND is_active = TRUE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String storedPassword = rs.getString("password");
                    System.out.println("DEBUG - Input Password: '" + password + "'");
                    System.out.println("DEBUG - Stored Password: '" + storedPassword + "'");
                    
                    // TODO: In production, use BCrypt or similar for password hashing
                    // For now, we compare plain text as requested for initial phase, 
                    // or if the DB has plain text passwords.
                    if (verifyPassword(password, storedPassword)) {
                        User user = new User();
                        user.setId(rs.getInt("id"));
                        user.setName(rs.getString("name"));
                        user.setEmail(rs.getString("email"));
                        user.setRole(rs.getString("role"));
                        user.setAdmin(rs.getBoolean("is_admin"));
                        user.setPhone(rs.getString("phone"));
                        user.setAddress(rs.getString("address"));
                        user.setProfileImage(rs.getString("profile_image"));
                        user.setActive(rs.getBoolean("is_active"));
                        
                        return user;
                    } else {
                        throw new Exception("Contraseña incorrecta");
                    }
                } else {
                    throw new Exception("Usuario no encontrado");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new Exception("Error de base de datos: " + e.getMessage());
        }
    }

    private boolean verifyPassword(String inputPassword, String storedPassword) {
        if (storedPassword == null) return false;
        
        // Fallback for plain text passwords (legacy or manually set)
        if (!storedPassword.startsWith("scrypt:")) {
             return inputPassword.equals(storedPassword);
        }

        try {
            // Parse Werkzeug format: scrypt:N:r:p$salt$hash
            String[] parts = storedPassword.split("\\$");
            if (parts.length != 3) return false;

            String params = parts[0]; // scrypt:32768:8:1
            String salt = parts[1];
            String hash = parts[2];

            String[] paramParts = params.split(":");
            if (paramParts.length != 4) return false;

            int N = Integer.parseInt(paramParts[1]);
            int r = Integer.parseInt(paramParts[2]);
            int p = Integer.parseInt(paramParts[3]);

            byte[] inputBytes = inputPassword.getBytes("UTF-8");
            byte[] saltBytes = salt.getBytes("UTF-8");

            byte[] storedHashBytes = hexStringToByteArray(hash);
            int dkLen = storedHashBytes.length;

            byte[] computed = org.bouncycastle.crypto.generators.SCrypt.generate(inputBytes, saltBytes, N, r, p, dkLen);

            return java.util.Arrays.equals(computed, storedHashBytes);

        } catch (Exception e) {
            System.err.println("Error verifying password: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private static byte[] hexStringToByteArray(String s) {
        int len = s.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4)
                                 + Character.digit(s.charAt(i+1), 16));
        }
        return data;
    }
}
