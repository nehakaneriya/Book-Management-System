package com.neha.bookSpringMvc.controller;

import com.neha.bookSpringMvc.entity.Book;
import com.neha.bookSpringMvc.repo.BookRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BookController {

    private final BookRepository bookRepository;

    // Constructor Injection
    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Browser se GET request aayegi: http://localhost:8080/books
    @GetMapping("/books")
    public String getAllBooks(Model model) {
        // Database se saare books le aayenge
        model.addAttribute("books", bookRepository.findAll());
        return "books"; // books.html page open karega
    }

    // Browser se POST request aayegi (nayi book add karne ke liye)
    @PostMapping("/add-book")
    public String addBook(@ModelAttribute Book book) {
        bookRepository.save(book); // DB me insert karega
        return "redirect:/books";  // wapas books list dikha do
    }

    // Nayi book add karne ka form show karne ke liye
    @GetMapping("/add-book")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book"; // add-book.html page open karega
    }

    // ------------------ UPDATE (Step 1: Show Form) ------------------
    // Browser se GET request aayegi: http://localhost:8080/edit-book/1
    // Yaha "1" book ka id hai jo edit karna hai
    @GetMapping("/edit-book/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        // Database se book nikaalo jiska id match kare
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book Id: " + id));

        // Us book ko form me bhejo taki purane data dikhe
        model.addAttribute("book", book);
        return "edit-book"; // edit-book.html page open karega
    }

    // ------------------ UPDATE (Step 2: Save Updated Data) ------------------
    // Browser se POST request aayegi jab user edit form submit karega
    @PostMapping("/update-book/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book) {
        // id set karna zaruri hai (warna naye record ki tarah save ho jayega)
        book.setId(id);

        // Update data database me save kar do
        bookRepository.save(book);

        // Update hone ke baad wapas book list dikha do
        return "redirect:/books";
    }


    // ------------------ DELETE ------------------
    // Browser se GET request aayegi: http://localhost:8080/delete-book/1
    @GetMapping("/delete-book/{id}")
    public String deleteBook(@PathVariable Long id) {
        // Database se check karo ki book exist karti hai
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book Id: " + id));

        // Agar book mili to delete kar do
        bookRepository.delete(book);

        // Delete hone ke baad wapas list dikha do
        return "redirect:/books";
    }

}

