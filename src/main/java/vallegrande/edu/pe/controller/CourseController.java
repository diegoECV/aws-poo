package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Course;
import vallegrande.edu.pe.service.CourseService;
import java.util.List;

public class CourseController {
    private CourseService courseService;

    public CourseController() {
        this.courseService = new CourseService();
    }

    public void createCourse(Course course) {
        courseService.createCourse(course);
    }

    public Course getCourseById(int id) {
        return courseService.getCourseById(id);
    }

    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    public void updateCourse(Course course) {
        courseService.updateCourse(course);
    }

    public void deleteCourse(int id) {
        courseService.deleteCourse(id);
    }
}
