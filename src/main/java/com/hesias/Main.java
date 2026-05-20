package com.hesias;

import com.hesias.entity.Book;
import com.hesias.entity.Library;
import com.hesias.service.BookService;
import com.hesias.service.LibraryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main implements CommandLineRunner {

    private final BookService bookService;
    private final LibraryService libraryService;

    public Main(BookService bookService, LibraryService libraryService) {
        this.bookService = bookService;
        this.libraryService = libraryService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) {
        Book book1 = new Book();
        book1.setTitle("Clean Code");

        Book book2 = new Book();
        book2.setTitle("Effective Java");

        Library library = new Library();
        library.setName("City Library");

        library.addBook(book1);
        library.addBook(book2);

        libraryService.saveLibrary(library);

        System.out.println("=== Liste des bibliothèques ===");
        System.out.println(libraryService.getAllLibraries());

        System.out.println("=== Liste des livres ===");
        System.out.println(bookService.getAllBooks());
    }
}