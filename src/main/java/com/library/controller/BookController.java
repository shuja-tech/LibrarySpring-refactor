package com.library.controller;

import com.library.model.Book;
import com.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/books")
public class BookController {
    
    @Autowired
    private LibraryService libraryService;
    
    @GetMapping
    public String listBooks(@RequestParam(required = false) String search, Model model) {
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("books", libraryService.searchBooksByTitle(search));
            model.addAttribute("search", search);
        } else {
            model.addAttribute("books", libraryService.getAllBooks());
        }
        return "books/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/add";
    }
    
    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        book.setPublishDate(LocalDate.now());
        libraryService.addBook(book);
        redirectAttributes.addFlashAttribute("success", "Book added successfully!");
        return "redirect:/books";
    }
    
    @GetMapping("/edit/{isbn}")
    public String showEditForm(@PathVariable String isbn, Model model) {
        Book book = libraryService.getBookByIsbn(isbn);
        if (book == null) {
            return "redirect:/books";
        }
        model.addAttribute("book", book);
        return "books/edit";
    }
    
    @PostMapping("/edit")
    public String updateBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        libraryService.updateBook(book);
        redirectAttributes.addFlashAttribute("success", "Book updated successfully!");
        return "redirect:/books";
    }
    
    @GetMapping("/delete/{isbn}")
    public String deleteBook(@PathVariable String isbn, RedirectAttributes redirectAttributes) {
        libraryService.deleteBook(isbn);
        redirectAttributes.addFlashAttribute("success", "Book deleted successfully!");
        return "redirect:/books";
    }
}
