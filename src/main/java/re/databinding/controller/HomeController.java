package re.databinding.controller;


import  org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import re.databinding.model.Student;

@Controller
public class HomeController {
//    @GetMapping("/")
//    public String home(Model model) {
//        model.addAttribute("student", new Student());
//        return "home";
//    }
    @GetMapping("/")
    public String homePage(Model model) {
        model.addAttribute("student", new Student());
        return "home";
    }

    @PostMapping("/submit")
    public String submit(@ModelAttribute("student") Student request, Model model) {
        boolean isValid = true; // hợp lệ

        // kiểm tra dữ liệu
        if (request.getId() == null || !request.getId().matches("^SV\\d{8}$")) {
            model.addAttribute("idError", "ID phải có định dạng SVxxxxxxx (x là số)");
            isValid = false;
        }
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            model.addAttribute("nameError", "Tên không được để trống");
            isValid = false;
        }
        if (request.getClassName() == null || request.getClassName().trim().isEmpty()) {
            model.addAttribute("classError", "Lớp không được để trống");
            isValid = false;
        }
        if (isValid) {
            model.addAttribute("successMessage", "Thông tin sinh viên hợp lệ");
        }

        return "home";
    }
}
