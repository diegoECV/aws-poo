package vallegrande.edu.pe;

import vallegrande.edu.pe.controller.LoginController;
import vallegrande.edu.pe.view.LoginFrame;

import javax.swing.*;

public class AppLauncher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            LoginController controller = new LoginController(loginFrame);
            controller.showLoginFrame();
        });
    }
}
