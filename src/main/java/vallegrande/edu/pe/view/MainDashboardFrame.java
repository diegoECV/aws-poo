package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.LoginController;
import vallegrande.edu.pe.model.User;

import javax.swing.*;
import java.awt.*;

public class MainDashboardFrame extends JFrame {
    private User currentUser;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    public MainDashboardFrame(User user) {
        this.currentUser = user;
        setTitle("Wawalu - Dashboard");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main layout
        setLayout(new BorderLayout());

        // Menu bar
        setJMenuBar(createMenuBar());

        // Sidebar
        JPanel sidebar = createSidebar();
        add(sidebar, BorderLayout.WEST);

        // Content Area
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(Color.WHITE);

        // Add default view (Dashboard Home)
        JPanel dashboardHome = createDashboardHome();
        contentPanel.add(dashboardHome, "HOME");

        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(Color.WHITE);
        sidebar.setPreferredSize(new Dimension(250, getHeight()));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(222, 226, 230)));

        // Logo / Brand
        JLabel brandLabel = new JLabel("Wawalu");
        brandLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        brandLabel.setForeground(new Color(13, 110, 253));
        brandLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(Box.createVerticalStrut(30));
        sidebar.add(brandLabel);
        sidebar.add(Box.createVerticalStrut(50));

        // Navigation Buttons
        addSidebarButton(sidebar, "🏠 Inicio", "HOME");
        addSidebarButton(sidebar, "📝 Admisiones", "ADMISSIONS");
        addSidebarButton(sidebar, "🎓 Matrículas", "ENROLLMENTS");
        addSidebarButton(sidebar, "👶 Estudiantes", "STUDENTS");
        addSidebarButton(sidebar, "👥 Usuarios", "USERS");
        addSidebarButton(sidebar, "📅 Calendario", "CALENDAR");
        addSidebarButton(sidebar, "📊 Reportes", "REPORTS");
        addSidebarButton(sidebar, "📰 Noticias", "NEWS");
        addSidebarButton(sidebar, "🖼️ Galería", "GALLERY");
        addSidebarButton(sidebar, "🛍️ Tienda", "SHOP");
        addSidebarButton(sidebar, "🍽️ Menú", "MENU");

        // Spacer to push logout to bottom
        sidebar.add(Box.createVerticalGlue());

        // Logout Button
        JButton logoutButton = new JButton("Cerrar Sesión");
        logoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutButton.setMaximumSize(new Dimension(200, 40));
        logoutButton.setBackground(new Color(220, 53, 69));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginController(new LoginFrame()).showLoginFrame();
        });
        sidebar.add(logoutButton);
        sidebar.add(Box.createVerticalStrut(20));

        return sidebar;
    }

    private JMenuBar createMenuBar() {
        JMenuBar mb = new JMenuBar();

        JMenu file = new JMenu("Archivo");
        JMenuItem exit = new JMenuItem("Salir");
        exit.addActionListener(e -> System.exit(0));
        file.add(exit);

        JMenu view = new JMenu("Ver");
        JMenuItem mStudents = new JMenuItem("Registro de niños");
        mStudents.addActionListener(e -> {
            contentPanel.add(new StudentsPanel(), "STUDENTS_MENU");
            cardLayout.show(contentPanel, "STUDENTS_MENU");
        });
        JMenuItem mReports = new JMenuItem("Reportes");
        mReports.addActionListener(e -> {
            contentPanel.add(new ReportsPanel(), "REPORTS_MENU");
            cardLayout.show(contentPanel, "REPORTS_MENU");
        });
        view.add(mStudents);
        view.add(mReports);

        JMenu help = new JMenu("Ayuda");
        JMenuItem about = new JMenuItem("Acerca de");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this, "Wawalu - Sistema de gestión\nVersión 1.0"));
        help.add(about);

        mb.add(file);
        mb.add(view);
        mb.add(help);
        return mb;
    }

    private void addSidebarButton(JPanel sidebar, String text, String cardName) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(220, 40));
        button.setBackground(Color.WHITE);
        button.setForeground(Color.DARK_GRAY);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Create a small colored icon to the left to replace emojis (some platforms
        // don't render them)
        Color iconColor = new Color(13, 110, 253);
        if ("ADMISSIONS".equals(cardName))
            iconColor = new Color(40, 167, 69);
        else if ("ENROLLMENTS".equals(cardName))
            iconColor = new Color(255, 193, 7);
        else if ("STUDENTS".equals(cardName))
            iconColor = new Color(102, 16, 242);
        else if ("USERS".equals(cardName))
            iconColor = new Color(23, 162, 184);
        else if ("REPORTS".equals(cardName))
            iconColor = new Color(220, 53, 69);
        ImageIcon icon = createColorIcon(iconColor, 14, 14);
        button.setIcon(icon);
        button.setIconTextGap(12);
        button.addActionListener(e -> {
            // Check if panel exists, if not create placeholder
            boolean panelExists = false;
            for (Component comp : contentPanel.getComponents()) {
                if (comp.isVisible()) { // This check is weak, but CardLayout doesn't expose keys easily
                    // In a real app we'd track added cards.
                    // For now, just show HOME or placeholder
                }
            }
            // For this phase, we just have HOME.
            if ("HOME".equals(cardName)) {
                cardLayout.show(contentPanel, "HOME");
            } else if ("ADMISSIONS".equals(cardName)) {
                // Refresh panel when showing
                contentPanel.add(new AdmissionsPanel(), "ADMISSIONS");
                cardLayout.show(contentPanel, "ADMISSIONS");
            } else if ("ENROLLMENTS".equals(cardName)) { // Was STUDENTS in sidebar, mapping to Enrollments for now or
                                                         // separate?
                // Let's map "Matrículas" to ENROLLMENTS
                contentPanel.add(new EnrollmentsPanel(), "ENROLLMENTS");
                cardLayout.show(contentPanel, "ENROLLMENTS");
            } else if ("STUDENTS".equals(cardName)) {
                contentPanel.add(new StudentsPanel(), "STUDENTS");
                cardLayout.show(contentPanel, "STUDENTS");
            } else if ("USERS".equals(cardName)) {
                contentPanel.add(new UsersPanel(), "USERS");
                cardLayout.show(contentPanel, "USERS");
            } else if ("CALENDAR".equals(cardName)) {
                contentPanel.add(new CalendarPanel(), "CALENDAR");
                cardLayout.show(contentPanel, "CALENDAR");
            } else if ("REPORTS".equals(cardName)) {
                contentPanel.add(new ReportsPanel(), "REPORTS");
                cardLayout.show(contentPanel, "REPORTS");
            } else if ("NEWS".equals(cardName)) {
                contentPanel.add(new NewsPanel(), "NEWS");
                cardLayout.show(contentPanel, "NEWS");
            } else if ("GALLERY".equals(cardName)) {
                contentPanel.add(new GalleryPanel(), "GALLERY");
                cardLayout.show(contentPanel, "GALLERY");
            } else if ("SHOP".equals(cardName)) {
                contentPanel.add(new ShopPanel(), "SHOP");
                cardLayout.show(contentPanel, "SHOP");
            } else if ("MENU".equals(cardName)) {
                contentPanel.add(new MenuPanel(), "MENU");
                cardLayout.show(contentPanel, "MENU");
            } else {
                // Temporary placeholder for other views
                JPanel placeholder = new JPanel();
                placeholder.add(new JLabel("Vista: " + text + " (En Construcción)"));
                contentPanel.add(placeholder, cardName);
                cardLayout.show(contentPanel, cardName);
            }
        });

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(5));
    }

    private ImageIcon createColorIcon(Color color, int w, int h) {
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(w, h,
                java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g = img.createGraphics();
        g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(color);
        g.fillRoundRect(0, 0, w - 1, h - 1, 6, 6);
        g.dispose();
        return new ImageIcon(img);
    }

    private JPanel createDashboardHome() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));

        JLabel welcomeLabel = new JLabel("Hola, " + currentUser.getName());
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));

        JLabel subLabel = new JLabel("Bienvenido al panel de administración.");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subLabel.setForeground(Color.GRAY);
        subLabel.setBorder(BorderFactory.createEmptyBorder(0, 30, 30, 30));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(new Color(248, 249, 250));
        header.add(welcomeLabel);
        header.add(subLabel);

        panel.add(header, BorderLayout.NORTH);

        // Stats cards could go here

        return panel;
    }
}
