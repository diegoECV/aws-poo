package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.GaleriaController;
import vallegrande.edu.pe.model.GalleryImage;

import javax.swing.*;
import java.awt.*;

public class GalleryDialog extends JDialog {
    private JTextField titleField;
    private JTextField categoryField;
    private JTextField imageUrlField;
    
    private GalleryImage image;
    private GaleriaController controller;
    private boolean saved = false;

    public GalleryDialog(Frame owner, GalleryImage image) {
        super(owner, image == null ? "Nueva Foto" : "Editar Foto", true);
        this.image = image;
        this.controller = new GaleriaController();
        
        setSize(400, 300);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        
        initComponents();
        if (image != null) {
            loadImageData();
        }
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Título:"));
        titleField = new JTextField();
        formPanel.add(titleField);

        formPanel.add(new JLabel("Categoría:"));
        categoryField = new JTextField();
        formPanel.add(categoryField);

        formPanel.add(new JLabel("URL Imagen:"));
        imageUrlField = new JTextField();
        formPanel.add(imageUrlField);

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

    private void loadImageData() {
        titleField.setText(image.getTitle());
        categoryField.setText(image.getCategory());
        imageUrlField.setText(image.getImageUrl());
    }

    private void save() {
        if (image == null) {
            image = new GalleryImage();
        }
        
        image.setTitle(titleField.getText());
        // Limit category to 50 chars (DB schema)
        String category = categoryField.getText();
        if (category != null && category.length() > 50) {
            category = category.substring(0, 50);
        }
        image.setCategory(category);
        // Limit imageUrl to 255 chars (DB schema)
        String imageUrl = imageUrlField.getText();
        if (imageUrl != null && imageUrl.length() > 255) {
            imageUrl = imageUrl.substring(0, 255);
        }
        image.setImageUrl(imageUrl);

        try {
            if (image.getId() == 0) {
                controller.create(image);
            } else {
                controller.update(image);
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
