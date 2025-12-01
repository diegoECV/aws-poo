package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Submission;
import vallegrande.edu.pe.service.SubmissionService;
import java.util.List;

public class SubmissionController {
    private SubmissionService submissionService;

    public SubmissionController() {
        this.submissionService = new SubmissionService();
    }

    public void createSubmission(Submission submission) {
        submissionService.createSubmission(submission);
    }

    public Submission getSubmissionById(int id) {
        return submissionService.getSubmissionById(id);
    }

    public List<Submission> getAllSubmissions() {
        return submissionService.getAllSubmissions();
    }

    public void updateSubmission(Submission submission) {
        submissionService.updateSubmission(submission);
    }

    public void deleteSubmission(int id) {
        submissionService.deleteSubmission(id);
    }
}
