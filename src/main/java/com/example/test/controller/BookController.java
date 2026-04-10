package com.example.test.controller;

import com.example.test.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping({"/"})
public class BookController {
    List<Book> bookList = new ArrayList<>();

    @GetMapping
    public String showList(Model model) {
        if (bookList.isEmpty()) {
            bookList.add(new Book(1, "Lão Hạc", "Nam Cao", 500000D));
            bookList.add(new Book(2, "Tắt đèn", "Ngô Tất Tố", 123000D));
            bookList.add(new Book(3, "Conan", "Gosho Aoyama", 21000D));
            bookList.add(new Book(4, "Sóng", "Xuân Quỳnh", 99000D));
            bookList.add(new Book(5, "Lọ Lem", "Cổ tích", 45000D));
        }
        model.addAttribute("listBooks", bookList);
        return "list-book";
    }

    @GetMapping("detail/{bookId}")
    public String showDetail(@PathVariable("bookId") Integer bookId, Model model) {
        Book found = null;
        for (Book b : bookList) {
            if (b.getId() == bookId) {
                found = b;
                break;
            }
        }
        model.addAttribute("book", found);
        return "detail-book";
    }

}
