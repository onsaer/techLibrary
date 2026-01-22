package com.techlibrary.business;

import com.techlibrary.dto.BorrowerDTO;
import com.techlibrary.entity.Borrower;
import com.techlibrary.repository.BorrowerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class BorrowerBusiness {

    private final BorrowerRepository borrowerRepository;

    public BorrowerDTO createBorrower(BorrowerDTO borrowerDTO) {
        Borrower borrower = Borrower.builder()
                .firstName(borrowerDTO.getFirstName())
                .lastName(borrowerDTO.getLastName())
                .email(borrowerDTO.getEmail())
                .build();
        
        Borrower savedBorrower = borrowerRepository.save(borrower);
        return mapToDTO(savedBorrower);
    }

    public List<BorrowerDTO> getAllBorrowers() {
        return borrowerRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private BorrowerDTO mapToDTO(Borrower borrower) {
        return BorrowerDTO.builder()
                .id(borrower.getId())
                .firstName(borrower.getFirstName())
                .lastName(borrower.getLastName())
                .email(borrower.getEmail())
                .build();
    }
}
