package com.example.BookApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Service.BookService;

@RestController
@RequestMapping("/book/v1")
public class BookController {

    @Autowired
     BookService bookService;
     

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/addBook")
    public ResponseEntity<?> addBook(@RequestBody Book book){
        Book savedBook = bookService.addBook(book);
        if(savedBook == null){
            return ResponseEntity.badRequest().body("Unable to add book");
        }
        return ResponseEntity.ok(savedBook);
    }

    @GetMapping("/getBook/{bookName}")
    public ResponseEntity<?> getBookByName(@PathVariable ("bookName") String name){
       final Book bookByName = bookService.getBookByName(name);
       if (bookByName==null) {
        return ResponseEntity.badRequest().body("Book Not Found");
        
       }
        return ResponseEntity.ok(bookByName);
    }

   @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book){
        Book updatedBook = bookService.updateBook(book);
        return ResponseEntity.ok(updatedBook);
    }

   @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Book> deleteBook(@PathVariable ("id") Integer id){
        bookService.deleteBook(id);
       return ResponseEntity.ok().build();
       
    }

}

