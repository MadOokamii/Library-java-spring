package com.hesias.demo;

import com.hesias.entity.Book;
import com.hesias.entity.Library;
import com.hesias.repository.BookRepository;
import com.hesias.repository.LibraryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoData implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final LibraryRepository libraryRepository;

    public DemoData(BookRepository bookRepository, LibraryRepository libraryRepository) {
        this.bookRepository = bookRepository;
        this.libraryRepository = libraryRepository;
    }

    @Override
    public void run(String... args) {
        Book book1 = new Book("Clean Code");
        Book book2 = new Book("Effective Java");

        Library library = new Library("City Library");

        library.addBook(book1);
        library.addBook(book2);

        libraryRepository.save(library);

        System.out.println("Toutes les bibliothèques :");
        System.out.println(libraryRepository.findAll());

        System.out.println("Tous les livres :");
        System.out.println(bookRepository.findAll());

        library.removeBook(book2);
        libraryRepository.save(library);

        System.out.println("Après suppression du livre 2 :");
        System.out.println(bookRepository.findAll());
    }
}