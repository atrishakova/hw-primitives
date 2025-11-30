package ru.netology.services;

public class TaxClass {
    public static int taxWithoutSpendings(int earnings) {
        return earnings * 6 / 100;
    }

    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;

        return Math.max(tax, 0);
    }
}
