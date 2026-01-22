package com.techlibrary.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowerDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
