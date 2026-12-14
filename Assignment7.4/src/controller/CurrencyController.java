package controller;

import dao.CurrencyDao;
import dao.TransactionDao;
import entity.Currency;
import entity.Transaction;

import java.util.List;

public class CurrencyController {

    private final CurrencyDao currencyDao = new CurrencyDao();
    private final TransactionDao transactionDao = new TransactionDao();

    public List<Currency> getCurrencies() {
        return currencyDao.findAll();
    }

    public double convert(double amount, Currency from, Currency to) {

        if (from == null || to == null) {
            throw new IllegalArgumentException("Select both currencies.");
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Enter a valid amount.");
        }

        double result = amount / from.getExchangeRate()
                * to.getExchangeRate();

        Transaction transaction = new Transaction(from, to, amount);

        transactionDao.persist(transaction);

        return result;
    }

    public void addCurrency(String code, String name, double rate) {

        if (code.isBlank() || name.isBlank()
                || !Double.isFinite(rate) || rate <= 0) {
            throw new IllegalArgumentException("Invalid currency details.");
        }

        Currency currency = new Currency(
                code.toUpperCase(), name, rate
        );

        currencyDao.persist(currency);
    }
}