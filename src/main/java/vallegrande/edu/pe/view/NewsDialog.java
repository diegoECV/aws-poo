package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.NoticiaController;
import vallegrande.edu.pe.model.News;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class NewsDialog extends JDialog {
    private JTextField titleField;
    private JTextArea contentArea;
    private JTextField imageUrlField;
    private JTextField dateField;
    
    private News news;
    private NoticiaController controller;
    private boolean saved = false;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public NewsDialog(Frame owner, News news) {
        super(owner, news == null ? "Nueva Noticia" : "Editar Noticia", true);
        this.news = news;
        this.controller = new NoticiaController();
        
        setSize(400, 500);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        
        initComponents();
        if (news != null) {
            loadNewsData();
        }
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Título:"));
        titleField = new JTextField();
        formPanel.add(titleField);

        formPanel.add(new JLabel("Contenido:"));
        contentArea = new JTextArea(3, 20);
        formPanel.add(new JScrollPane(contentArea));

        formPanel.add(new JLabel("URL Imagen:"));
        imageUrlField = new JTextField();
        formPanel.add(imageUrlField);

        formPanel.add(new JLabel("Fecha de creación:"));
        dateField = new JTextField(dateFormat.format(new Date()));
        dateField.setEditable(false);
        formPanel.add(dateField);

        add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Guardar");
        saveButton.setBackground(new Color(13, 110, 253));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> save());
        
        JButton cancelButton = new JButton("Cancelar");
        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadNewsData() {
        titleField.setText(news.getTitle());
        contentArea.setText(news.getContent());
        imageUrlField.setText(news.getImageUrl());
        if (news.getCreatedAt() != null) {
            dateField.setText(dateFormat.format(news.getCreatedAt()));
        }
    }

    private void save() {
        if (news == null) {
            news = new News();
        }
        
        news.setTitle(titleField.getText());
        news.setContent(contentArea.getText());
        String imageUrl = imageUrlField.getText();
        if (imageUrl != null && imageUrl.length() > 255) {
            imageUrl = imageUrl.substring(0, 255);
        }
        news.setImageUrl(imageUrl);
        // La fecha de creación se gestiona automáticamente en la base de datos

        try {
            if (news.getId() == 0) {
                controller.create(news);
            } else {
                controller.update(news);
            }
            saved = true;
            dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isSaved() {
        return saved;
    }
}
