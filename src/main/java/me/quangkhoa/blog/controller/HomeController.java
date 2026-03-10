package me.quangkhoa.blog.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {


    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("name", "Thiều Quang Khoa");
        model.addAttribute("birthday", "05/11/2000");
        model.addAttribute("university", "Đại học FPT Hà Nội");
        return "index";
    }
}
