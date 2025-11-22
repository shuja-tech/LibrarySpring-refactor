package com.library.controller;

import com.library.model.IssuedBook;
import com.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/issues")
public class IssueController {
    
    @Autowired
    private LibraryService libraryService;
    
    @GetMapping
    public String listIssuedBooks(Model model) {
        model.addAttribute("issuedBooks", libraryService.getActiveIssuedBooks());
        return "issues/list";
    }
    
    @GetMapping("/return/{issueId}")
    public String returnBook(@PathVariable String issueId, RedirectAttributes redirectAttributes) {
        double fine = libraryService.returnBook(issueId);
        
        if (fine > 0) {
            redirectAttributes.addFlashAttribute("warning", 
                String.format("Book returned successfully! Fine: Rs. %.2f", fine));
        } else {
            redirectAttributes.addFlashAttribute("success", "Book returned successfully!");
        }
        
        return "redirect:/issues";
    }
    
    @GetMapping("/history")
    public String showHistory(Model model) {
        model.addAttribute("issuedBooks", libraryService.getAllIssuedBooks());
        return "issues/history";
    }
}
