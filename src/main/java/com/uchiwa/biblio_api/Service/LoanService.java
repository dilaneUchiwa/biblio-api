package com.uchiwa.biblio_api.service;

import com.uchiwa.biblio_api.model.*;
import com.uchiwa.biblio_api.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

@Service
@Transactional
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final StudentRepository studentRepository;

    public LoanService(LoanRepository loanRepository, BookRepository bookRepository, StudentRepository studentRepository) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.studentRepository = studentRepository;
    }

    public Loan borrow(Long bookId, Long studentId, int days) {
        Book b = bookRepository.findById(bookId).orElseThrow();
        if (b.getAvailableCopies() == null || b.getAvailableCopies() <= 0) throw new IllegalStateException("No copies available");
        Student s = studentRepository.findById(studentId).orElseThrow();
        b.setAvailableCopies(b.getAvailableCopies() - 1);
        Loan loan = Loan.builder().book(b).student(s).borrowedAt(LocalDate.now()).dueAt(LocalDate.now().plusDays(days)).status(LoanStatus.BORROWED).build();
        bookRepository.save(b);
        return loanRepository.save(loan);
    }

    public Loan returnBook(Long loanId) {
        Loan l = loanRepository.findById(loanId).orElseThrow();
        if (l.getReturnedAt() != null) return l;
        l.setReturnedAt(LocalDate.now());
        l.setStatus(LoanStatus.RETURNED);
        Book b = l.getBook();
        b.setAvailableCopies(b.getAvailableCopies() + 1);
        bookRepository.save(b);
        return loanRepository.save(l);
    }
}
