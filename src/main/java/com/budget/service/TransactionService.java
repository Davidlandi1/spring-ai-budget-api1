package com.budget.service;

import com.budget.dto.BudgetSummaryResponse;
import com.budget.model.Transaction;
import com.budget.model.TransactionType;
import com.budget.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public Transaction create(Transaction transaction) {
        if (transaction.getAmount() == null || transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor da transação deve ser maior que zero.");
        }
        return repository.save(transaction);
    }

    public List<Transaction> findAll() {
        return repository.findAll();
    }

    public List<Transaction> findByType(TransactionType type) {
        return repository.findByType(type);
    }

    public List<Transaction> findByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Transação não encontrada para o ID: " + id);
        }
        repository.deleteById(id);
    }

    public BudgetSummaryResponse getSummary() {
        List<Transaction> all = repository.findAll();

        BigDecimal totalIncome = all.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalExpense = all.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal balance = totalIncome.subtract(totalExpense);

        return new BudgetSummaryResponse(totalIncome, totalExpense, balance, all.size());
    }

    public Transaction processVoiceCommand(String command) {
        String normalized = command.toLowerCase().trim();

        TransactionType type = (normalized.contains("recebi") || normalized.contains("ganhei") || normalized.contains("salário") || normalized.contains("salario") || normalized.contains("entrada"))
                ? TransactionType.INCOME
                : TransactionType.EXPENSE;

        Pattern pattern = Pattern.compile("(\\d+(?:[.,]\\d{1,2})?)");
        Matcher matcher = pattern.matcher(normalized);

        if (!matcher.find()) {
            throw new IllegalArgumentException("Não foi possível identificar um valor numérico no comando: " + command);
        }

        String valueStr = matcher.group(1).replace(",", ".");
        BigDecimal amount = new BigDecimal(valueStr);

        String category = (type == TransactionType.INCOME) ? "Receita" : "Geral";
        if (normalized.contains("almoço") || normalized.contains("almoco") || normalized.contains("comida") || normalized.contains("restaurante") || normalized.contains("mercado")) {
            category = "Alimentação";
        } else if (normalized.contains("uber") || normalized.contains("transporte") || normalized.contains("gasolina")) {
            category = "Transporte";
        } else if (normalized.contains("salário") || normalized.contains("salario")) {
            category = "Salário";
        }

        Transaction transaction = new Transaction(command.trim(), amount, type, category);
        return repository.save(transaction);
    }
}
