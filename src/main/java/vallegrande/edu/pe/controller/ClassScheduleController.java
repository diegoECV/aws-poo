package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.ClassSchedule;
import vallegrande.edu.pe.service.ClassScheduleService;
import java.util.List;

public class ClassScheduleController {
    private ClassScheduleService classScheduleService;

    public ClassScheduleController() {
        this.classScheduleService = new ClassScheduleService();
    }

    public void createClassSchedule(ClassSchedule schedule) {
        classScheduleService.createClassSchedule(schedule);
    }

    public ClassSchedule getClassScheduleById(int id) {
        return classScheduleService.getClassScheduleById(id);
    }

    public List<ClassSchedule> getAllClassSchedules() {
        return classScheduleService.getAllClassSchedules();
    }

    public void updateClassSchedule(ClassSchedule schedule) {
        classScheduleService.updateClassSchedule(schedule);
    }

    public void deleteClassSchedule(int id) {
        classScheduleService.deleteClassSchedule(id);
    }
}
