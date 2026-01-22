package com.techlibrary.service;

import com.techlibrary.business.BorrowerBusiness;
import com.techlibrary.dto.BorrowerDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrowers")
@RequiredArgsConstructor
public class BorrowerService {

    private final BorrowerBusiness borrowerBusiness;

    @PostMapping
    public ResponseEntity<BorrowerDTO> createBorrower(@RequestBody BorrowerDTO borrowerDTO) {
        return new ResponseEntity<>(borrowerBusiness.createBorrower(borrowerDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BorrowerDTO>> getAllBorrowers() {
        return ResponseEntity.ok(borrowerBusiness.getAllBorrowers());
    }
}
