package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.CommentController;
import vallegrande.edu.pe.model.Comment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TestimoniosPanel extends JPanel {
    private CommentController commentController;
    private JTable testimoniosTable;
    private DefaultTableModel tableModel;

    public TestimoniosPanel() {
        this.commentController = new CommentController();
        setLayout(new BorderLayout());
        initComponents();
        loadTestimonios();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Nombre", "Relación", "Comentario", "Fecha", "Aprobado", "Acciones"
        }, 0);
        testimoniosTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(testimoniosTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadTestimonios() {
        tableModel.setRowCount(0);
        List<Comment> testimonios = commentController.getAllComments();
        if (testimonios != null) {
            for (Comment cmt : testimonios) {
                tableModel.addRow(new Object[]{
                        cmt.getId(),
                        cmt.getName(),
                        cmt.getRelation(),
                        cmt.getComment(),
                        cmt.getCreatedAt(),
                        cmt.isApproved(),
                        "Ver Detalles"
                });
            }
        }
    }
}
