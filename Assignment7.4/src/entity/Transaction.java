package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "source_currency_id")
    private Currency sourceCurrency;

    @ManyToOne(optional = false)
    @JoinColumn(name = "target_currency_id")
    private Currency targetCurrency;

    @Column(nullable = false)
    private double amount;

    public Transaction() {
    }

    public Transaction(Currency sourceCurrency,
                       Currency targetCurrency,
                       double amount) {
        this.sourceCurrency = sourceCurrency;
        this.targetCurrency = targetCurrency;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public Currency getSourceCurrency() {
        return sourceCurrency;
    }

    public Currency getTargetCurrency() {
        return targetCurrency;
    }

    public double getAmount() {
        return amount;
    }
}