package com.techlibrary.business;

import com.techlibrary.dto.BookDTO;
import com.techlibrary.entity.Book;
import com.techlibrary.entity.BookStatus;
import com.techlibrary.entity.Borrower;
import com.techlibrary.repository.BookRepository;
import com.techlibrary.repository.BorrowerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookBusinessTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private BorrowerRepository borrowerRepository;

    @InjectMocks
    private BookBusiness bookBusiness;

    private Borrower borrower;
    private Book book;

    @BeforeEach
    void setUp() {
        borrower = Borrower.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .books(new ArrayList<>())
                .build();

        book = Book.builder()
                .id(1L)
                .title("Effective Java")
                .author("Joshua Bloch")
                .status(BookStatus.DISPONIBLE)
                .build();
    }

    @Test
    void borrowBook_Success() {
        // Arrange
        // L'emprunteur a 1 livre (donc < 3)
        borrower.getBooks().add(new Book());
        
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(borrowerRepository.findById(1L)).thenReturn(Optional.of(borrower));
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        // Act
        BookDTO result = bookBusiness.borrowBook(1L, 1L);

        // Assert
        assertNotNull(result);
        assertEquals(BookStatus.EMPRUNTE, result.getStatus());
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    void borrowBook_Failure_QuotaExceeded() {
        // Arrange
        // L'emprunteur a déjà 3 livres
        borrower.getBooks().add(new Book());
        borrower.getBooks().add(new Book());
        borrower.getBooks().add(new Book());

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(borrowerRepository.findById(1L)).thenReturn(Optional.of(borrower));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            bookBusiness.borrowBook(1L, 1L);
        });

        assertEquals("Borrower has reached the quota of 3 books", exception.getMessage());
        verify(bookRepository, never()).save(any(Book.class));
    }
}
