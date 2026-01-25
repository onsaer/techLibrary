package be.smals.techlibrary.business;

import be.smals.dmfa.techlibrary.api.representation.BorrowerDTO;

import java.util.List;

public interface BorrowersBusiness {
    List<BorrowerDTO> getAllBorrowers();
    BorrowerDTO createBorrower(BorrowerDTO borrowerDTO);
}
