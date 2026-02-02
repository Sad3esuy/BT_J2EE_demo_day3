package com.example.btj2eeday3.controller;

import com.example.btj2eeday3.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @Autowired
    private BookService bookService;

    @GetMapping({"/", "/home"})
    public String index(Model model){
        model.addAttribute("books", bookService.getAllBook());
        return "books";
    }
}
