package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.User;
import vallegrande.edu.pe.service.AuthService;
import vallegrande.edu.pe.view.LoginFrame;
import vallegrande.edu.pe.view.MainDashboardFrame;
import vallegrande.edu.pe.view.UserDialog;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController {
    private LoginFrame loginFrame;
    private AuthService authService;

    public LoginController(LoginFrame loginFrame) {
        this.loginFrame = loginFrame;
        this.authService = new AuthService();

        this.loginFrame.addLoginListener(new LoginListener());
        this.loginFrame.addRegisterListener(new RegisterListener());
    }

    public void showLoginFrame() {
        loginFrame.setVisible(true);
    }

    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String email = loginFrame.getEmail();
            String password = loginFrame.getPassword();

            if (email.isEmpty() || password.isEmpty()) {
                loginFrame.showErrorMessage("Por favor ingrese correo y contraseña.");
                return;
            }

            try {
                User user = authService.login(email, password);
                if (user != null) {
                    // Login successful
                    loginFrame.dispose(); // Close login window
                    openDashboard(user);
                }
            } catch (Exception ex) {
                loginFrame.showErrorMessage(ex.getMessage());
            }
        }
    }

    class RegisterListener implements ActionListener {
        @Override
        public void actionPerformed(java.awt.event.ActionEvent e) {
            // Open the user dialog for new user registration
            UserDialog dialog = new UserDialog(loginFrame, null);
            dialog.setVisible(true);
            if (dialog.isSaved()) {
                loginFrame.showInfoMessage("Registro completado. Puedes iniciar sesión ahora.");
            }
        }
    }

    private void openDashboard(User user) {
        MainDashboardFrame dashboard = new MainDashboardFrame(user);
        dashboard.setVisible(true);
    }
}
