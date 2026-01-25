package be.smals.techlibrary.repository.entity;

import jakarta.persistence.*;

import java.util.Objects;


@Entity
@Table(name = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


}
