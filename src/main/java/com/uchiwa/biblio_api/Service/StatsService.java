package com.uchiwa.biblio_api.service;

import com.uchiwa.biblio_api.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StatsService {
    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;

    public StatsService(BookRepository bookRepository, LoanRepository loanRepository) {
        this.bookRepository = bookRepository;
        this.loanRepository = loanRepository;
    }

    public Map<String, Object> libraryStats() {
        Map<String, Object> m = new HashMap<>();
        m.put("bookCount", bookRepository.count());
        m.put("loanCount", loanRepository.count());
        return m;
    }
}
