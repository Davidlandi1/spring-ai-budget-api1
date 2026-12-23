package com.budget.controller;

import com.budget.dto.BudgetSummaryResponse;
import com.budget.dto.VoiceCommandRequest;
import com.budget.model.Transaction;
import com.budget.model.TransactionType;
import com.budget.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Transaction> create(@Valid @RequestBody Transaction transaction) {
        Transaction saved = service.create(transaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/voice-command")
    public ResponseEntity<Transaction> processVoiceCommand(@Valid @RequestBody VoiceCommandRequest request) {
        Transaction saved = service.processVoiceCommand(request.command());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<Transaction> findAll(
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) String category
    ) {
        if (type != null) {
            return service.findByType(type);
        }
        if (category != null && !category.isBlank()) {
            return service.findByCategory(category);
        }
        return service.findAll();
    }

    @GetMapping("/summary")
    public BudgetSummaryResponse getSummary() {
        return service.getSummary();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
