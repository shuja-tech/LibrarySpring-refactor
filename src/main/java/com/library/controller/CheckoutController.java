package com.library.controller;

import com.library.model.*;
import com.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {
    
    @Autowired
    private LibraryService libraryService;
    
    @GetMapping
    public String showCheckoutPage(Model model) {
        model.addAttribute("books", libraryService.getAllBooks());
        model.addAttribute("members", libraryService.getAllMembers());
        model.addAttribute("checkoutRequests", libraryService.getAllCheckoutRequests());
        return "checkout/request";
    }
    
    @PostMapping("/request")
    public String createCheckoutRequest(
            @RequestParam String memberId,
            @RequestParam String isbn,
            RedirectAttributes redirectAttributes) {
        
        Member member = libraryService.getMemberById(memberId);
        Book book = libraryService.getBookByIsbn(isbn);
        
        if (member == null || book == null) {
            redirectAttributes.addFlashAttribute("error", "Invalid member or book!");
            return "redirect:/checkout";
        }
        
        if (!book.isAvailable()) {
            redirectAttributes.addFlashAttribute("error", "Book is not available!");
            return "redirect:/checkout";
        }
        
        CheckoutRequest request = new CheckoutRequest(
            member.getMemberId(),
            member.getName(),
            book.getIsbn(),
            book.getTitle()
        );
        
        libraryService.addCheckoutRequest(request);
        redirectAttributes.addFlashAttribute("success", "Checkout request added to queue!");
        return "redirect:/checkout";
    }
    
    @GetMapping("/process")
    public String processNextRequest(RedirectAttributes redirectAttributes) {
        CheckoutRequest request = libraryService.processNextCheckoutRequest();
        
        if (request != null) {
            redirectAttributes.addFlashAttribute("success", 
                "Processed checkout for: " + request.getBookTitle() + " to " + request.getMemberName());
        } else {
            redirectAttributes.addFlashAttribute("error", "No pending checkout requests!");
        }
        
        return "redirect:/checkout";
    }
}
