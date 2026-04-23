package com.management_edupath.service;

import com.management_edupath.model.Course;
import com.management_edupath.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getCourses(String level, Double maxFee) {
        return courseRepository.filterCourses(level, maxFee);
    }

    public Course getCourseById(String id) {
        Optional<Course> course = courseRepository.findById(id);
        return course.orElse(null);
    }

    public void updateCourse(Course course) {
        courseRepository.updateCourse(course);
    }

    public boolean deleteCourse(String id) throws Exception {
        Course course = getCourseById(id);
        if (course != null) {
            if (course.getStudentCount() == 0) {
                courseRepository.deleteCourse(id);
                return true;
            } else {
                throw new Exception("Không thể hủy khóa học đã có học viên đăng ký");
            }
        }
        return false;
    }
}
