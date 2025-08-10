package com.uchiwa.biblio_api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.uchiwa.biblio_api.service.*;
import com.uchiwa.biblio_api.model.*;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService) { this.loanService = loanService; }

    @PostMapping("/borrow")
    public ResponseEntity<Loan> borrow(@RequestParam Long bookId, @RequestParam Long studentId, @RequestParam(defaultValue = "14") int days) {
        return new ResponseEntity<>(loanService.borrow(bookId, studentId, days), HttpStatus.CREATED);
    }

    @PostMapping("/{loanId}/return")
    public Loan returnBook(@PathVariable Long loanId) { return loanService.returnBook(loanId); }
}
