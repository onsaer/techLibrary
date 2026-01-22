package com.techlibrary.business;

import com.techlibrary.dto.BookDTO;
import com.techlibrary.dto.BorrowerDTO;
import com.techlibrary.entity.Book;
import com.techlibrary.entity.BookStatus;
import com.techlibrary.entity.Borrower;
import com.techlibrary.repository.BookRepository;
import com.techlibrary.repository.BorrowerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class BookBusiness {

    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;

    public BookDTO createBook(BookDTO bookDTO) {
        Book book = Book.builder()
                .title(bookDTO.getTitle())
                .author(bookDTO.getAuthor())
                .status(BookStatus.DISPONIBLE)
                .build();
        
        Book savedBook = bookRepository.save(book);
        return mapToDTO(savedBook);
    }

    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public BookDTO borrowBook(Long bookId, Long borrowerId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        
        Borrower borrower = borrowerRepository.findById(borrowerId)
                .orElseThrow(() -> new RuntimeException("Borrower not found"));

        // Rule 1: Book must be available
        if (book.getStatus() != BookStatus.DISPONIBLE) {
            throw new RuntimeException("Book is not available");
        }

        // Rule 2: Quota check (max 3 books)
        // Note: In a real scenario, we might want to fetch the size more efficiently
        // Assuming borrower.getBooks() is loaded or we use a count query
        int currentLoans = borrower.getBooks() != null ? borrower.getBooks().size() : 0;
        if (currentLoans >= 3) {
            throw new RuntimeException("Borrower has reached the quota of 3 books");
        }

        book.setBorrower(borrower);
        book.setStatus(BookStatus.EMPRUNTE);
        
        Book savedBook = bookRepository.save(book);
        return mapToDTO(savedBook);
    }

    private BookDTO mapToDTO(Book book) {
        BorrowerDTO borrowerDTO = null;
        if (book.getBorrower() != null) {
            borrowerDTO = BorrowerDTO.builder()
                    .id(book.getBorrower().getId())
                    .firstName(book.getBorrower().getFirstName())
                    .lastName(book.getBorrower().getLastName())
                    .email(book.getBorrower().getEmail())
                    .build();
        }

        return BookDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .status(book.getStatus())
                .borrower(borrowerDTO)
                .build();
    }
}
