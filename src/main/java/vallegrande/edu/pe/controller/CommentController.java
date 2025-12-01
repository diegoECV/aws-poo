package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Comment;
import vallegrande.edu.pe.service.CommentService;
import java.util.List;

public class CommentController {
    private CommentService commentService;

    public CommentController() {
        this.commentService = new CommentService();
    }

    public void createComment(Comment comment) {
        commentService.createComment(comment);
    }

    public Comment getCommentById(int id) {
        return commentService.getCommentById(id);
    }

    public List<Comment> getAllComments() {
        return commentService.getAllComments();
    }

    public void updateComment(Comment comment) {
        commentService.updateComment(comment);
    }

    public void deleteComment(int id) {
        commentService.deleteComment(id);
    }
}
