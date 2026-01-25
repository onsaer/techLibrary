package be.smals.techlibrary.business;

import be.smals.dmfa.techlibrary.api.representation.BorrowerDTO;
import be.smals.techlibrary.repository.entity.Borrower;
import be.smals.techlibrary.repository.BorrowerRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional
public class BorrowersBusinessImpl implements BorrowersBusiness {


    @Override
    public List<BorrowerDTO> getAllBorrowers() {
        return List.of();
    }

    @Override
    public BorrowerDTO createBorrower(BorrowerDTO borrowerDTO) {
        return null;
    }
}
