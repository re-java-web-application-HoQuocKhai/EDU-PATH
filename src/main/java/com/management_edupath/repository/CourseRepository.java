package com.management_edupath.repository;

import com.management_edupath.model.Course;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course("IELTS-6.5", "IELTS 6.5 Intensive", "Advanced", 5500000.0, "Lộ trình học IELTS 6.5 trong 3 tháng", "Nguyễn Văn A", "3 Tháng", LocalDate.of(2024, 6, 15), 20));
        courses.add(new Course("TOEIC-500", "TOEIC 500+", "Beginner", 2000000.0, "Khóa học TOEIC căn bản mục tiêu 500+", "Trần Thị B", "2 Tháng", LocalDate.of(2024, 7, 1), 15));
        courses.add(new Course("COMM-INT", "Giao tiếp Trung cấp", "Intermediate", 3500000.0, "Khóa học giao tiếp phản xạ trung cấp", "Lê Văn C", "4 Tháng", LocalDate.of(2024, 8, 10), 0));
        courses.add(new Course("IELTS-5.0", "IELTS 5.0 Foundation", "Intermediate", 4500000.0, "Xây dựng nền tảng vững chắc cho IELTS", "Phạm Thị D", "4 Tháng", LocalDate.of(2024, 9, 5), 18));
        courses.add(new Course("ENG-BEG", "Tiếng Anh cho người mất gốc", "Beginner", 1500000.0, "Lấy lại căn bản tiếng Anh nhanh chóng", "Hoàng Văn E", "1.5 Tháng", LocalDate.of(2024, 5, 20), 0));
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public List<Course> filterCourses(String level, Double maxFee) {
        return courses.stream()
                .filter(c -> (level == null || level.isEmpty() || c.getLevel().equalsIgnoreCase(level)))
                .filter(c -> (maxFee == null || c.getTuitionFee() <= maxFee))
                .collect(Collectors.toList());
    }

    public Optional<Course> findById(String id) {
        return courses.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public void updateCourse(Course updatedCourse) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(updatedCourse.getId())) {
                courses.set(i, updatedCourse);
                return;
            }
        }
    }

    public void deleteCourse(String id) {
        courses.removeIf(c -> c.getId().equals(id));
    }
}
