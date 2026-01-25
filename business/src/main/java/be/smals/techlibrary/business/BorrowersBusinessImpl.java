package be.smals.techlibrary.business;

import be.smals.dmfa.techlibrary.api.representation.BorrowerDTO;
import be.smals.techlibrary.repository.Borrower;
import be.smals.techlibrary.repository.BorrowerRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional
public class BorrowersBusinessImpl implements BorrowersBusiness {

    private final BorrowerRepository borrowerRepository;

    public BorrowersBusinessImpl(BorrowerRepository borrowerRepository) {
        this.borrowerRepository = borrowerRepository;
    }

    @Override
    public List<BorrowerDTO> getAllBorrowers() {
        return borrowerRepository.findAll().stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public BorrowerDTO createBorrower(BorrowerDTO borrowerDTO) {
        Borrower borrower = new Borrower();
        borrower.setFirstName(borrowerDTO.getFirstName());
        borrower.setLastName(borrowerDTO.getLastName());
        borrower.setEmail(borrowerDTO.getEmail());
        
        Borrower savedBorrower = borrowerRepository.save(borrower);
        return mapToDTO(savedBorrower);
    }

    private BorrowerDTO mapToDTO(Borrower borrower) {
        return new BorrowerDTO()
                .id(borrower.getId())
                .firstName(borrower.getFirstName())
                .lastName(borrower.getLastName())
                .email(borrower.getEmail());
    }
}
