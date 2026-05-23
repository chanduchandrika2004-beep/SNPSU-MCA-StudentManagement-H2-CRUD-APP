package com.snpsu.StudentManagementCRUD;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){
        this.service = service; // This helps to access methods
    }

    // All the HTML Files are shown by String methods
    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("students", service.getAll());
        model.addAttribute("student", new Student());
        return "index"; // We should have a file caleed index.html
    }
    @PostMapping("/save")
    public String save(@ModelAttribute Student student){
        service.save(student);
        return "redirect:/"; // Display to homepage only

    }
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model){
        Student student = service.getById(id);
        model.addAttribute("student", student);
        return "edit"; // This will open the edit.html file
    }
    @PostMapping("/update")
    public String update(@ModelAttribute Student student){
        service.save(student);
        return "redirect:/"; // After updating go to homepage
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/"; // After deleting go to homepage
    }
}

