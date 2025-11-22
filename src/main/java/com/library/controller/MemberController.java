package com.library.controller;

import com.library.model.Member;
import com.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/members")
public class MemberController {
    
    @Autowired
    private LibraryService libraryService;
    
    @GetMapping
    public String listMembers(Model model) {
        model.addAttribute("members", libraryService.getAllMembers());
        return "members/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("member", new Member());
        return "members/add";
    }
    
    @PostMapping("/add")
    public String addMember(@ModelAttribute Member member, RedirectAttributes redirectAttributes) {
        member.setJoinDate(LocalDate.now());
        libraryService.addMember(member);
        redirectAttributes.addFlashAttribute("success", "Member registered successfully!");
        return "redirect:/members";
    }
    
    @GetMapping("/edit/{memberId}")
    public String showEditForm(@PathVariable String memberId, Model model) {
        Member member = libraryService.getMemberById(memberId);
        if (member == null) {
            return "redirect:/members";
        }
        model.addAttribute("member", member);
        return "members/edit";
    }
    
    @PostMapping("/edit")
    public String updateMember(@ModelAttribute Member member, RedirectAttributes redirectAttributes) {
        libraryService.updateMember(member);
        redirectAttributes.addFlashAttribute("success", "Member updated successfully!");
        return "redirect:/members";
    }
    
    @GetMapping("/delete/{memberId}")
    public String deleteMember(@PathVariable String memberId, RedirectAttributes redirectAttributes) {
        libraryService.deleteMember(memberId);
        redirectAttributes.addFlashAttribute("success", "Member deleted successfully!");
        return "redirect:/members";
    }
}
