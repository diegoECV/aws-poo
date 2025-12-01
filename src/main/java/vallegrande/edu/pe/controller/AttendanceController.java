package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Attendance;
import vallegrande.edu.pe.service.AttendanceService;
import java.util.List;

public class AttendanceController {
    private AttendanceService attendanceService;

    public AttendanceController() {
        this.attendanceService = new AttendanceService();
    }

    public void createAttendance(Attendance attendance) {
        attendanceService.createAttendance(attendance);
    }

    public Attendance getAttendanceById(int id) {
        return attendanceService.getAttendanceById(id);
    }

    public List<Attendance> getAllAttendances() {
        return attendanceService.getAllAttendances();
    }

    public void updateAttendance(Attendance attendance) {
        attendanceService.updateAttendance(attendance);
    }

    public void deleteAttendance(int id) {
        attendanceService.deleteAttendance(id);
    }
}
