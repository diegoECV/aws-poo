package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.NoticiaController;
import vallegrande.edu.pe.model.News;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class NewsPanel extends JPanel {
    private JPanel contentPanel;
    private NoticiaController controller;

    public NewsPanel() {
        this.controller = new NoticiaController();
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
        
        JLabel titleLabel = new JLabel("Noticias y Eventos");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        JButton newButton = new JButton("Nueva Noticia");
        newButton.setBackground(new Color(13, 110, 253));
        newButton.setForeground(Color.WHITE);
        newButton.setFocusPainted(false);
        newButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        newButton.addActionListener(e -> openNewsDialog(null));

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(newButton, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);

        // Content Area (Grid)
        contentPanel = new JPanel(new GridLayout(0, 3, 20, 20)); // 3 columns
        contentPanel.setBackground(new Color(248, 249, 250));
        
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadData() {
        contentPanel.removeAll();
        try {
            List<News> list = controller.getAll();
            for (News n : list) {
                addNewsCard(n);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void addNewsCard(News news) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 1));
        card.setPreferredSize(new Dimension(300, 350)); // Fixed size for grid

        // Image Placeholder
        JLabel imageLabel = new JLabel("Imagen", SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(300, 150));
        imageLabel.setBackground(Color.LIGHT_GRAY);
        imageLabel.setOpaque(true);
        if (news.getImageUrl() != null && !news.getImageUrl().isEmpty()) {
             // In a real app, load image from URL. For now, just text.
             imageLabel.setText("<html><div style='text-align:center'>Imagen<br>" + news.getImageUrl() + "</div></html>");
        }
        card.add(imageLabel, BorderLayout.NORTH);

        // Content
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel dateLabel = new JLabel("📅 " + news.getPublishDate());
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        dateLabel.setForeground(Color.GRAY);
        
        JLabel titleLabel = new JLabel("<html><b>" + news.getTitle() + "</b></html>");
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        
        JLabel contentLabel = new JLabel("<html>" + (news.getContent().length() > 50 ? news.getContent().substring(0, 50) + "..." : news.getContent()) + "</html>");
        contentLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        contentLabel.setForeground(Color.DARK_GRAY);

        infoPanel.add(dateLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(titleLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(contentLabel);
        
        card.add(infoPanel, BorderLayout.CENTER);

        // Actions
        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actionsPanel.setBackground(Color.WHITE);
        
        JButton editButton = new JButton("✏️ Editar");
        editButton.setBorderPainted(false);
        editButton.setContentAreaFilled(false);
        editButton.addActionListener(e -> openNewsDialog(news));
        
        JButton deleteButton = new JButton("🗑️ Eliminar");
        deleteButton.setBorderPainted(false);
        deleteButton.setContentAreaFilled(false);
        deleteButton.setForeground(Color.RED);
        deleteButton.addActionListener(e -> deleteNews(news.getId()));

        actionsPanel.add(editButton);
        actionsPanel.add(deleteButton);
        
        card.add(actionsPanel, BorderLayout.SOUTH);

        contentPanel.add(card);
    }

    private void openNewsDialog(News news) {
        NewsDialog dialog = new NewsDialog((JFrame) SwingUtilities.getWindowAncestor(this), news);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            loadData();
        }
    }

    private void deleteNews(int id) {
        int confirm = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar esta noticia?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.delete(id);
                loadData();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
