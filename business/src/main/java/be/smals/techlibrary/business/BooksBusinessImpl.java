package be.smals.techlibrary.business;

import be.smals.dmfa.techlibrary.api.representation.BookDTO;
import be.smals.dmfa.techlibrary.api.representation.BorrowerDTO;
import be.smals.techlibrary.repository.Book;
import be.smals.techlibrary.repository.BookRepository;
import be.smals.techlibrary.repository.Borrower;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@Transactional
public class BooksBusinessImpl implements BooksBusiness {

    private final BookRepository bookRepository;

    public BooksBusinessImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::mapToBookDTO)
                .toList();
    }

    private BookDTO mapToBookDTO(Book book) {
        var bookDTO = new BookDTO()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .borrower(mapToBorrowerDTO(book.getBorrower()));

        if (book.getStatus() != null) {
            try {
                bookDTO.status(BookDTO.StatusEnum.fromValue(book.getStatus().name()));
            } catch (IllegalArgumentException e) {
                // Fallback or log if needed
            }
        }
        return bookDTO;
    }

    private BorrowerDTO mapToBorrowerDTO(Borrower borrower) {
        return Optional.ofNullable(borrower)
                .map(b -> new BorrowerDTO()
                        .id(b.getId())
                        .firstName(b.getFirstName())
                        .lastName(b.getLastName())
                        .email(b.getEmail()))
                .orElse(null);
    }
}
