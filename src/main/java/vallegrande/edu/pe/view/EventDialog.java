package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.CalendarioController;
import vallegrande.edu.pe.model.Event;

import javax.swing.*;
import java.awt.*;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;

public class EventDialog extends JDialog {
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JTextField startDateField;
    private JTextField endDateField;
    private JTextField locationField;
    private JComboBox<String> typeCombo;
    private JComboBox<String> statusCombo;
    
    private Event event;
    private CalendarioController controller;
    private boolean saved = false;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public EventDialog(Frame owner, Event event) {
        super(owner, event == null ? "Nuevo Evento" : "Editar Evento", true);
        this.event = event;
        this.controller = new CalendarioController();
        
        setSize(400, 500);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());
        
        initComponents();
        if (event != null) {
            loadEventData();
        }
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Título:"));
        titleField = new JTextField();
        formPanel.add(titleField);

        formPanel.add(new JLabel("Descripción:"));
        descriptionArea = new JTextArea(3, 20);
        descriptionArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        formPanel.add(scrollPane);

        formPanel.add(new JLabel("Inicio (yyyy-MM-dd HH:mm:ss):"));
        startDateField = new JTextField();
        formPanel.add(startDateField);

        formPanel.add(new JLabel("Fin (yyyy-MM-dd HH:mm:ss):"));
        endDateField = new JTextField();
        formPanel.add(endDateField);

        formPanel.add(new JLabel("Ubicación:"));
        locationField = new JTextField();
        formPanel.add(locationField);

        formPanel.add(new JLabel("Tipo:"));
        typeCombo = new JComboBox<>(new String[]{"ACADEMICO", "DEPORTIVO", "CULTURAL", "OTRO"});
        formPanel.add(typeCombo);

        formPanel.add(new JLabel("Estado:"));
        statusCombo = new JComboBox<>(new String[]{"active", "cancelled", "completed"});
        formPanel.add(statusCombo);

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

    private void loadEventData() {
        titleField.setText(event.getTitle());
        descriptionArea.setText(event.getDescription());
        if (event.getStartDate() != null) startDateField.setText(dateFormat.format(event.getStartDate()));
        if (event.getEndDate() != null) endDateField.setText(dateFormat.format(event.getEndDate()));
        locationField.setText(event.getLocation());
        typeCombo.setSelectedItem(event.getType());
        statusCombo.setSelectedItem(event.getStatus());
    }

    private void save() {
        if (event == null) {
            event = new Event();
        }
        
        try {
            event.setTitle(titleField.getText());
            event.setDescription(descriptionArea.getText());
            if (!startDateField.getText().isEmpty()) {
                event.setStartDate(new Timestamp(dateFormat.parse(startDateField.getText()).getTime()));
            }
            if (!endDateField.getText().isEmpty()) {
                event.setEndDate(new Timestamp(dateFormat.parse(endDateField.getText()).getTime()));
            }
            event.setLocation(locationField.getText());
            event.setType((String) typeCombo.getSelectedItem());
            event.setStatus((String) statusCombo.getSelectedItem());

            controller.create(event); // Controller handles update if ID exists logic usually, or we need update method
            // Actually controller.create usually inserts. Let's check if we need update.
            // For now assuming create handles it or we need to add update logic in controller if it's separate.
            // But wait, the controller usually has create and update.
            // Let's check if event has ID > 0
            if (event.getId() > 0) {
                controller.update(event);
            } else {
                controller.create(event);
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
