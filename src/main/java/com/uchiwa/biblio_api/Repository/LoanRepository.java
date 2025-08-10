package com.uchiwa.biblio_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uchiwa.biblio_api.model.Loan;
import java.util.*;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByStudentId(Long studentId);
    List<Loan> findByBookIdAndReturnedAtIsNull(Long bookId);
}
