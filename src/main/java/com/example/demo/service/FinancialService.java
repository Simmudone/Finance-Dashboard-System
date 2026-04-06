package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repository.FinancialRecordRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class FinancialService {

    private final FinancialRecordRepository repo;

    public FinancialService(FinancialRecordRepository repo) {
        this.repo = repo;
    }

    public FinancialRecord create(FinancialRecord record) {
        if (record.getAmount() <= 0) {
            throw new RuntimeException("Amount must be positive");
        }
        return repo.save(record);
    }

    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Map<String, Double> getSummary() {
        List<FinancialRecord> records = repo.findAll();

        double income = 0;
        double expense = 0;

        for (FinancialRecord r : records) {
            if (r.getType() == Type.INCOME) income += r.getAmount();
            else expense += r.getAmount();
        }

        Map<String, Double> summary = new HashMap<>();
        summary.put("totalIncome", income);
        summary.put("totalExpense", expense);
        summary.put("netBalance", income - expense);

        return summary;
    }
}