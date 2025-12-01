package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.StudentDocument;
import vallegrande.edu.pe.service.StudentDocumentService;
import java.util.List;

public class StudentDocumentController {
    private StudentDocumentService studentDocumentService;

    public StudentDocumentController() {
        this.studentDocumentService = new StudentDocumentService();
    }

    public void createStudentDocument(StudentDocument document) {
        studentDocumentService.createStudentDocument(document);
    }

    public StudentDocument getStudentDocumentById(int id) {
        return studentDocumentService.getStudentDocumentById(id);
    }

    public List<StudentDocument> getAllStudentDocuments() {
        return studentDocumentService.getAllStudentDocuments();
    }

    public void updateStudentDocument(StudentDocument document) {
        studentDocumentService.updateStudentDocument(document);
    }

    public void deleteStudentDocument(int id) {
        studentDocumentService.deleteStudentDocument(id);
    }
}
