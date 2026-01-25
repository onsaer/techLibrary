package be.smals.techlibrary.service.resource;

import be.smals.dmfa.techlibrary.api.representation.BorrowerDTO;
import be.smals.techlibrary.api.BorrowersApi;
import be.smals.techlibrary.business.BorrowersBusiness;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BorrowersApiImpl implements BorrowersApi {

    private final BorrowersBusiness borrowersBusiness;

    public BorrowersApiImpl(BorrowersBusiness borrowersBusiness) {
        this.borrowersBusiness = borrowersBusiness;
    }

    @Override
    public ResponseEntity<BorrowerDTO> createBorrower(BorrowerDTO borrowerDTO) {
        return new ResponseEntity<>(borrowersBusiness.createBorrower(borrowerDTO), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<List<BorrowerDTO>> getAllBorrowers() {
        return ResponseEntity.ok(borrowersBusiness.getAllBorrowers());
    }
}
