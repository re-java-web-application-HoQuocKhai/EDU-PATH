package com.management_edupath.controller;

import com.management_edupath.model.Course;
import com.management_edupath.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping("/course")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/list")
    public String listCourses(@RequestParam(value = "level", required = false) String level,
                              @RequestParam(value = "maxFee", required = false) Double maxFee,
                              Model model) {
        List<Course> courses = courseService.getCourses(level, maxFee);
        model.addAttribute("courses", courses);
        model.addAttribute("level", level);
        model.addAttribute("maxFee", maxFee);
        return "course/list";
    }

    @GetMapping("/detail/{id}")
    public String courseDetail(@PathVariable("id") String id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/course/list";
        }
        model.addAttribute("course", course);
        return "course/detail";
    }

    @GetMapping("/edit/{id}")
    public String editCourseForm(@PathVariable("id") String id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/course/list";
        }
        model.addAttribute("course", course);
        return "course/edit";
    }

    @PostMapping("/update")
    public String updateCourse(@ModelAttribute("course") Course courseUpdateData, RedirectAttributes redirectAttributes) {
        Course existingCourse = courseService.getCourseById(courseUpdateData.getId());
        if (existingCourse != null) {
            existingCourse.setTuitionFee(courseUpdateData.getTuitionFee());
            existingCourse.setStartDate(courseUpdateData.getStartDate());
            courseService.updateCourse(existingCourse);
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật khóa học thành công!");
        }
        return "redirect:/course/list";
    }

    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") String id, RedirectAttributes redirectAttributes) {
        try {
            boolean deleted = courseService.deleteCourse(id);
            if (deleted) {
                redirectAttributes.addFlashAttribute("successMessage", "Đã hủy khóa học thành công.");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/course/list";
    }
}
