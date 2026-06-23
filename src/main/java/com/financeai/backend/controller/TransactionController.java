package com.financeai.backend.controller;

import com.financeai.backend.dto.TransactionRequest;
import com.financeai.backend.model.Transaction;
import com.financeai.backend.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController                    // = @Controller + @ResponseBody
@RequestMapping("/api/transactions") // prefixo de todas as rotas desta classe
public class TransactionController {

    // Injeção de dependência — Spring injeta automaticamente
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // GET /api/transactions — lista todas as transações
    @GetMapping
    public ResponseEntity<List<Transaction>> findAll() {
        return ResponseEntity.ok(transactionService.findAll());
    }

    // POST /api/transactions — cria nova transação
    @PostMapping
    public ResponseEntity<Transaction> create(@Valid @RequestBody TransactionRequest request) {
        Transaction created = transactionService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // GET /api/transactions/summary — retorna resumo de receitas e despesas
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Double>> getSummary() {
        return ResponseEntity.ok(Map.of(
                "totalReceitas", transactionService.getTotalByType("RECEITA"),
                "totalDespesas", transactionService.getTotalByType("DESPESA")
        ));
    }
}