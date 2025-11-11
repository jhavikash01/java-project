package com.example.demo;

import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // Show form and student list
    @GetMapping("/view")
    public String viewStudents(Model model) {
        Student newStudent = new Student();

        // Add 5 empty results for the form
        List<Result> emptyResults = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            emptyResults.add(new Result());
        }
        newStudent.setResults(emptyResults);

        model.addAttribute("student", newStudent);
        model.addAttribute("students", studentRepository.findAll());
        return "Portal"; // Make sure your file is named Portal.html (capital P)
    }

    // Save student and results, return to the same page
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student, Model model) {
        List<Result> validResults = new ArrayList<>();
        for (Result res : student.getResults()) {
            if (res.getSubject() != null && !res.getSubject().isBlank()
                    && res.getGrade() != null && !res.getGrade().isBlank()) {
                res.setStudent(student); // Set back-reference
                validResults.add(res);
            }
        }
        student.setResults(validResults);
        studentRepository.save(student);

        // Prepare fresh form and updated list
        Student newStudent = new Student();
        List<Result> emptyResults = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            emptyResults.add(new Result());
        }
        newStudent.setResults(emptyResults);

        model.addAttribute("student", newStudent);
        model.addAttribute("students", studentRepository.findAll());
        return "Portal"; // Do not redirect, just reload the same form page
    }

    // View individual report
    @GetMapping("/report/{id}")
    public String viewIndividualReport(@PathVariable("id") Long id, Model model) {
        Student student = studentRepository.findById(id).orElse(null);
        model.addAttribute("student", student);
        return "studentReport"; // studentReport.html must exist
    }
}
