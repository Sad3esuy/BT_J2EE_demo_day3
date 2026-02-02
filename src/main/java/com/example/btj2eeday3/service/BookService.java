package com.example.btj2eeday3.service;

import com.example.btj2eeday3.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    List<Book> listBook = new ArrayList<>(List.of(
            new Book(1L,"Lập Trình Hướng Đối Tượng","Nguyễn Văn A"),
            new Book(2L,"Cấu Trúc Dữ Liệu và Giải Thuật", "Nguyễn Thu Thuý"),
            new Book(3L,"Toán Rời Rạc","Đau Thị Răng")
    ));
    private Long nextId = 4L;
    public List<Book> getAllBook(){
        return listBook;
    }

    public Book getBookById(Long id){
        return listBook.stream().filter(book->book.getId().equals(id)).findFirst().orElse(null);
    }

    public void addBook(Book book){
        book.setId(nextId++);
        listBook.add(book);
    }

    public void updateBook(Long id, Book book){
        listBook.stream().filter(b -> b.getId().equals(id)).findFirst().ifPresent(b-> {
            b.setTitle(book.getTitle());
            b.setAuthor(book.getAuthor());
        });
    }

    public void deleteBook(Long id){
        listBook.removeIf(b->b.getId().equals(id));
    }
}
