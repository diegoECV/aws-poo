package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Complaint;
import vallegrande.edu.pe.service.ComplaintService;
import java.util.List;

public class ComplaintController {
    private ComplaintService complaintService;

    public ComplaintController() {
        this.complaintService = new ComplaintService();
    }

    public void createComplaint(Complaint complaint) {
        complaintService.createComplaint(complaint);
    }

    public Complaint getComplaintById(int id) {
        return complaintService.getComplaintById(id);
    }

    public List<Complaint> getAllComplaints() {
        return complaintService.getAllComplaints();
    }

    public void updateComplaint(Complaint complaint) {
        complaintService.updateComplaint(complaint);
    }

    public void deleteComplaint(int id) {
        complaintService.deleteComplaint(id);
    }
}
