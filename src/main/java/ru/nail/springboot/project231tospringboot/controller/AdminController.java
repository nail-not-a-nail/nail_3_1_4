package ru.nail.springboot.project231tospringboot.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import ru.nail.springboot.project231tospringboot.models.User;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @GetMapping
    public ModelAndView adminPage(@AuthenticationPrincipal User currentUser) {
        ModelAndView mav = new ModelAndView("main");
        mav.addObject("currentUser", currentUser);
        mav.addObject("viewMode", "admin");
        mav.addObject("isAdmin", true);
        return mav;
    }
}
