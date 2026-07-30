package com.example.spring_demo.dto;

import java.math.BigDecimal;

public class UpdateAccountDto {
    private String ownerName;
    private String email;
    private BigDecimal balance;
    private String status;

    public UpdateAccountDto() {
    }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
