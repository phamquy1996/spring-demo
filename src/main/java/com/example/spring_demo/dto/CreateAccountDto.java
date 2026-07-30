package com.example.spring_demo.dto;

import java.math.BigDecimal;

public class CreateAccountDto {
    private String accountNumber;
    private String ownerName;
    private String email;
    private BigDecimal initialBalance;

    public CreateAccountDto() {
    }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public BigDecimal getInitialBalance() { return initialBalance; }
    public void setInitialBalance(BigDecimal initialBalance) { this.initialBalance = initialBalance; }
}
