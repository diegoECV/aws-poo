package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.TiendaController;
import vallegrande.edu.pe.model.Product;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class ProductDialog extends JDialog {
    private JTextField nameField;
    private JTextArea descriptionArea;
    private JTextField categoryField;
    private JTextField priceField;
    private JTextField stockField;
    private JTextField imageUrlField;
    private JCheckBox activeCheck;
    
    private Product product;
    private TiendaController controller;
    private boolean saved = false;

    public ProductDialog(Frame owner, Product product) {
        super(owner, product == null ? "Nuevo Producto" : "Editar Producto", true);
        this.product = product;
        this.controller = new TiendaController();
        
        setSize(400, 500);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        
        initComponents();
        if (product != null) {
            loadProductData();
        }
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Nombre:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Descripción:"));
        descriptionArea = new JTextArea(3, 20);
        formPanel.add(new JScrollPane(descriptionArea));

        formPanel.add(new JLabel("Categoría:"));
        categoryField = new JTextField();
        formPanel.add(categoryField);

        formPanel.add(new JLabel("Precio (S/.):"));
        priceField = new JTextField();
        formPanel.add(priceField);

        formPanel.add(new JLabel("Stock:"));
        stockField = new JTextField();
        formPanel.add(stockField);

        formPanel.add(new JLabel("URL Imagen:"));
        imageUrlField = new JTextField();
        formPanel.add(imageUrlField);

        formPanel.add(new JLabel("Activo:"));
        activeCheck = new JCheckBox();
        activeCheck.setSelected(true);
        formPanel.add(activeCheck);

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

    private void loadProductData() {
        nameField.setText(product.getName());
        descriptionArea.setText(product.getDescription());
        categoryField.setText(product.getCategory());
        priceField.setText(product.getPrice().toString());
        stockField.setText(String.valueOf(product.getStock()));
        imageUrlField.setText(product.getImageUrl());
        activeCheck.setSelected(product.isActive());
    }

    private void save() {
        if (product == null) {
            product = new Product();
        }
        
        product.setName(nameField.getText());
        product.setDescription(descriptionArea.getText());
        product.setCategory(categoryField.getText());
        try {
            product.setPrice(new BigDecimal(priceField.getText()));
            product.setStock(Integer.parseInt(stockField.getText()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio o Stock inválidos.");
            return;
        }
        product.setImageUrl(imageUrlField.getText());
        product.setActive(activeCheck.isSelected());

        try {
            if (product.getId() == 0) {
                controller.create(product);
            } else {
                controller.update(product);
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
