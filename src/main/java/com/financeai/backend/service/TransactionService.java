package com.financeai.backend.service;

import com.financeai.backend.dto.TransactionRequest;
import com.financeai.backend.model.Transaction;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service  // Spring gerencia esta classe automaticamente
public class TransactionService {

    // Por enquanto, lista em memória (próxima fase: banco de dados)
    private final List<Transaction> transactions = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Transaction> findAll() {
        return transactions;
    }

    public Transaction create(TransactionRequest request) {
        var transaction = new Transaction(
                idCounter.getAndIncrement(),
                request.description(),   // Record usa método sem "get"
                request.amount(),
                request.category(),
                request.type()
        );
        transactions.add(transaction);
        return transaction;
    }

    public Double getTotalByType(String type) {
        return transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase(type))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
}