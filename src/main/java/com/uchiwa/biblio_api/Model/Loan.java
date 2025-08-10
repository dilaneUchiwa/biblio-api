package com.uchiwa.biblio_api.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "loans")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "book_id")
    private Book book;
    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    private Student student;
    @Column(nullable = false)
    private LocalDate borrowedAt;
    private LocalDate dueAt;
    private LocalDate returnedAt;
    @Enumerated(EnumType.STRING)
    private LoanStatus status;
}