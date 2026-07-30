package com.example.spring_demo.service;

import com.example.spring_demo.dto.CreateAccountDto;
import com.example.spring_demo.dto.UpdateAccountDto;
import com.example.spring_demo.entity.BankAccount;

import java.util.List;

public interface BankAccountService {
    BankAccount createAccount(CreateAccountDto dto);
    List<BankAccount> getAllAccounts();
    BankAccount getAccountById(Long id);
    BankAccount updateAccount(Long id, UpdateAccountDto dto);
    void deleteAccount(Long id);
}
