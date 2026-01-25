package be.smals.techlibrary.business;

import be.smals.dmfa.techlibrary.api.representation.BookDTO;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional
public class BooksBusinessImpl implements BooksBusiness {

    @Override
    public List<BookDTO> getAllBooks() {
        return null;
    }


}
