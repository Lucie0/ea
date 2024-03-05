package cz.mendelu.ea.domain.account;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.mendelu.ea.domain.transaction.Transaction;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Account {

    @NotNull
    private Long id;

    @NotEmpty
    private String owner;

    @NotNull
    @Min(0)
    private double balance;

    @NotNull
    @JsonIgnore
    private List<Transaction> transactions;

    public Account(Long id, String owner, double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public int getTransactionCount() {
        return transactions.size();
    }
}
