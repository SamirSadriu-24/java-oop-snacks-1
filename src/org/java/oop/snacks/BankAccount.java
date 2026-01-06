package org.java.oop.snacks;

import java.math.BigDecimal;

public class BankAccount {
    private int accountNumber;
    private BigDecimal accountBalance = BigDecimal.ZERO;

    public BankAccount(int accountNumber) {
        this.accountNumber = accountNumber;
        this.accountBalance = BigDecimal.ZERO;
    }

    public int getAccountNumber() {
        return this.accountNumber;
    }

    public BigDecimal getAccountBalance() {
        return this.accountBalance;
    }

    public BigDecimal depositMoney(double money) {
        return depositMoney(BigDecimal.valueOf(money));
    }

    public BigDecimal depositMoney(BigDecimal money) {
        this.accountBalance = this.accountBalance.add(money);
        return this.accountBalance;
    }

    public BigDecimal withDrawMoney(double money) {
        return withDrawMoney(BigDecimal.valueOf(money));
    }

    public BigDecimal withDrawMoney(BigDecimal money) {
        this.accountBalance = this.accountBalance.subtract(money);
        return this.accountBalance;
    }

}
