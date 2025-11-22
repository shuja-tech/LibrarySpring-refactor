package com.library.controller;

import com.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @Autowired
    private LibraryService libraryService;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalBooks", libraryService.getTotalBooks());
        model.addAttribute("availableBooks", libraryService.getAvailableBooks());
        model.addAttribute("totalMembers", libraryService.getTotalMembers());
        model.addAttribute("pendingCheckouts", libraryService.getPendingCheckouts());
        model.addAttribute("activeIssues", libraryService.getActiveIssues());
        return "index";
    }
}
