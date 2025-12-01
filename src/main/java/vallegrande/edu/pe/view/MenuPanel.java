package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.MenuController;
import vallegrande.edu.pe.model.Menu;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MenuPanel extends JPanel {
    private JPanel contentPanel;
    private MenuController controller;

    public MenuPanel() {
        this.controller = new MenuController();
        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 250));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();
        loadData();
    }

    private void initComponents() {
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(248, 249, 250));
        
        JLabel titleLabel = new JLabel("Menú Semanal");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        JButton newButton = new JButton("Agregar Menú");
        newButton.setBackground(new Color(13, 110, 253));
        newButton.setForeground(Color.WHITE);
        newButton.setFocusPainted(false);
        newButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        newButton.addActionListener(e -> openMenuDialog(null));

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(newButton, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);

        // Content Area (Grid for Days)
        contentPanel = new JPanel(new GridLayout(1, 5, 15, 0)); // 5 columns (Mon-Fri)
        contentPanel.setBackground(new Color(248, 249, 250));
        
        add(contentPanel, BorderLayout.CENTER);
    }

    private void loadData() {
        contentPanel.removeAll();
        try {
            List<Menu> allMenus = controller.getAll();
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("EEEE", new java.util.Locale("es", "ES"));
            Map<String, List<Menu>> menusByDay = allMenus.stream()
                .collect(Collectors.groupingBy(m -> sdf.format(m.getDate())));

            String[] days = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};
            
            for (String day : days) {
                contentPanel.add(createDayCard(day, menusByDay.get(day)));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private JPanel createDayCard(String day, List<Menu> menus) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(222, 226, 230), 1));

        // Header
        JLabel dayLabel = new JLabel(day, SwingConstants.CENTER);
        dayLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        dayLabel.setOpaque(true);
        dayLabel.setBackground(new Color(232, 240, 254));
        dayLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        card.add(dayLabel, BorderLayout.NORTH);

        // Content
        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        itemsPanel.setBackground(Color.WHITE);
        itemsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        if (menus != null) {
            for (Menu m : menus) {
                JPanel item = new JPanel(new BorderLayout());
                item.setBackground(Color.WHITE);
                item.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(240, 240, 240)));
                
                JLabel typeLabel = new JLabel(m.getType());
                typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
                typeLabel.setForeground(m.getType().equals("ALMUERZO") ? new Color(255, 100, 50) : new Color(50, 200, 100));
                
                JLabel descLabel = new JLabel("<html>" + m.getMealDescription() + "</html>");
                descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                
                JPanel textPanel = new JPanel(new GridLayout(2, 1));
                textPanel.setBackground(Color.WHITE);
                textPanel.add(typeLabel);
                textPanel.add(descLabel);
                
                JButton editBtn = new JButton("✏️");
                editBtn.setBorderPainted(false);
                editBtn.setContentAreaFilled(false);
                editBtn.addActionListener(e -> openMenuDialog(m));

                item.add(textPanel, BorderLayout.CENTER);
                item.add(editBtn, BorderLayout.EAST);
                
                itemsPanel.add(item);
                itemsPanel.add(Box.createVerticalStrut(10));
            }
        } else {
            JLabel emptyLabel = new JLabel("Sin menú asignado");
            emptyLabel.setForeground(Color.LIGHT_GRAY);
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            itemsPanel.add(emptyLabel);
        }

        card.add(new JScrollPane(itemsPanel), BorderLayout.CENTER);
        return card;
    }

    private void openMenuDialog(Menu menu) {
        MenuDialog dialog = new MenuDialog((JFrame) SwingUtilities.getWindowAncestor(this), menu);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            loadData();
        }
    }
}
