package org.example.session09_bai4.controller;

import org.example.session09_bai4.model.ShopRegisterForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes("shopForm")
public class ShopRegisterController {

    @ModelAttribute("shopForm")
    public ShopRegisterForm initForm() {
        return new ShopRegisterForm();
    }

    // Step 1
    @GetMapping("/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step1")
    public String handleStep1(@ModelAttribute("shopForm") ShopRegisterForm form) {
        return "redirect:/step2";
    }

    // Step 2
    @GetMapping("/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String handleStep2(@ModelAttribute("shopForm") ShopRegisterForm form) {
        return "redirect:/step3";
    }

    // Step 3
    @GetMapping("/step3")
    public String step3() {
        return "step3";
    }

    @PostMapping("/step3")
    public String finish(@ModelAttribute("shopForm") ShopRegisterForm form,
                         SessionStatus sessionStatus,
                         Model model) {
        // TODO: Lưu DB tại đây
        model.addAttribute("message", "Đăng ký thành công!");

        //  Dọn dẹp session để tránh tràn RAM
        sessionStatus.setComplete();

        return "step3";
    }
}