package be.smals.techlibrary.business;

import be.smals.dmfa.techlibrary.api.representation.BookDTO;

import java.util.List;

public interface BooksBusiness {
    List<BookDTO> getAllBooks();
}
