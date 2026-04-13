package re.databinding.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import re.databinding.model.RestaurantProfile;

@Controller
@RequestMapping("/merchant")
public class MerchantController {

    @GetMapping("/profile")
    public String showForm(Model model) {
        model.addAttribute("profile", new RestaurantProfile());
        return "profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(@ModelAttribute("profile") RestaurantProfile profile,
                                Model model) {

        System.out.println("Tên quán: " + profile.getName());
        System.out.println("SĐT: " + profile.getPhone());
        System.out.println("Active: " + profile.isActive());

        model.addAttribute("success", "Cập nhật thành công!");

        return "profile";
    }
}