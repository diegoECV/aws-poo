package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.CommentController;
import vallegrande.edu.pe.model.Comment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CommentsPanel extends JPanel {
    private CommentController commentController;
    private JTable commentsTable;
    private DefaultTableModel tableModel;

    public CommentsPanel() {
        this.commentController = new CommentController();
        setLayout(new BorderLayout());
        initComponents();
        loadComments();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID", "Nombre", "Relación", "Comentario", "Fecha", "Aprobado", "Acciones"
        }, 0);
        commentsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(commentsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadComments() {
        tableModel.setRowCount(0);
        List<Comment> comments = commentController.getAllComments();
        if (comments != null) {
            for (Comment cmt : comments) {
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
