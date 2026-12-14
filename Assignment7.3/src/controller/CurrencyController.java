package controller;

import dao.CurrencyDao;
import entity.Currency;

import java.util.List;

public class CurrencyController {

    private final CurrencyDao currencyDao = new CurrencyDao();

    public List<Currency> getCurrencies() {
        return currencyDao.findAll();
    }

    public double convert(double amount, Currency from, Currency to) {

        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Invalid amount.");
        }

        if (from == null || to == null) {
            throw new IllegalArgumentException("Please select currencies.");
        }

        if (from.getExchangeRate() <= 0 || to.getExchangeRate() <= 0) {
            throw new IllegalArgumentException("Invalid exchange rate.");
        }

        return amount / from.getExchangeRate() * to.getExchangeRate();
    }

    public void addCurrency(String code, String name, double rate) {

        if (code == null || !code.matches("[A-Za-z]{3}")) {
            throw new IllegalArgumentException("Enter a valid currency code.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Enter currency name.");
        }

        if (!Double.isFinite(rate) || rate <= 0) {
            throw new IllegalArgumentException("Enter a valid exchange rate.");
        }

        Currency currency = new Currency(
                code.toUpperCase(java.util.Locale.ROOT),
                name.trim(),
                rate
        );

        currencyDao.persist(currency);
    }
}
