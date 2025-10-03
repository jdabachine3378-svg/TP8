package com.example.tp;

public class Bitcoin implements PaymentMethod {
    private String walletAddress;
    private double balance;

    public Bitcoin(String walletAddress, double balance) {
        this.walletAddress = walletAddress;
        this.balance = balance;
    }

    @Override
    public String getName() { return "Bitcoin"; }

    @Override
    public boolean pay(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.printf("BTC: paiement %.2f OK, nouveau solde=%.2f%n", amount, balance);
            return true;
        }
        System.out.printf("BTC: fonds insuffisants (montant=%.2f, solde=%.2f)%n", amount, balance);
        return false;
    }

    @Override
    public boolean refund(double amount) {
        balance += amount;
        System.out.printf("BTC: remboursé %.2f, solde=%.2f%n", amount, balance);
        return true;
    }

    public String getWalletAddress() { return walletAddress; }
    public double getBalance() { return balance; }
}