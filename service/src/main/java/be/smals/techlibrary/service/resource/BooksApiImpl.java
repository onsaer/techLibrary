package be.smals.techlibrary.service.resource;

import be.smals.dmfa.techlibrary.api.representation.BookDTO;
import be.smals.techlibrary.api.BooksApi;
import be.smals.techlibrary.business.BooksBusiness;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BooksApiImpl implements BooksApi {

    private final BooksBusiness booksBusiness;

    public BooksApiImpl(BooksBusiness booksBusiness) {
        this.booksBusiness = booksBusiness;
    }

    @Override
    public ResponseEntity<BookDTO> borrowBook(Long bookId, Long borrowerId) {
        return ResponseEntity.notFound().build();
//        return null;
    }

    @Override
    public ResponseEntity<BookDTO> createBook(BookDTO bookDTO) {
        return null;
    }

    @Override
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        return ResponseEntity.ok(this.booksBusiness.getAllBooks());
    }
}
