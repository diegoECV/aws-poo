package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Assignment;
import vallegrande.edu.pe.service.AssignmentService;
import java.util.List;

public class AssignmentController {
    private AssignmentService assignmentService;

    public AssignmentController() {
        this.assignmentService = new AssignmentService();
    }

    public void createAssignment(Assignment assignment) {
        assignmentService.createAssignment(assignment);
    }

    public Assignment getAssignmentById(int id) {
        return assignmentService.getAssignmentById(id);
    }

    public List<Assignment> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }

    public void updateAssignment(Assignment assignment) {
        assignmentService.updateAssignment(assignment);
    }

    public void deleteAssignment(int id) {
        assignmentService.deleteAssignment(id);
    }
}
