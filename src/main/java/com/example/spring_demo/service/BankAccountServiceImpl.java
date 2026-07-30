package com.example.spring_demo.service;

import com.example.spring_demo.dto.CreateAccountDto;
import com.example.spring_demo.dto.UpdateAccountDto;
import com.example.spring_demo.entity.BankAccount;
import com.example.spring_demo.exception.BadRequestException;
import com.example.spring_demo.exception.ResourceNotFoundException;
import com.example.spring_demo.repository.BankAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BankAccountServiceImpl implements BankAccountService {

    private final BankAccountRepository repository;

    public BankAccountServiceImpl(BankAccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public BankAccount createAccount(CreateAccountDto dto) {
        if (dto.getAccountNumber() == null || dto.getAccountNumber().trim().isEmpty()) {
            throw new BadRequestException("Số tài khoản không được để trống");
        }
        if (dto.getOwnerName() == null || dto.getOwnerName().trim().isEmpty()) {
            throw new BadRequestException("Tên chủ tài khoản không được để trống");
        }
        if (repository.existsByAccountNumber(dto.getAccountNumber())) {
            throw new BadRequestException("Số tài khoản đã tồn tại trên hệ thống");
        }

        BankAccount account = new BankAccount(
                dto.getAccountNumber().trim(),
                dto.getOwnerName().trim(),
                dto.getEmail() != null ? dto.getEmail().trim() : "",
                dto.getInitialBalance()
        );

        return repository.save(account);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BankAccount> getAllAccounts() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public BankAccount getAccountById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tài khoản ngân hàng ID = " + id));
    }

    @Override
    public BankAccount updateAccount(Long id, UpdateAccountDto dto) {
        BankAccount account = getAccountById(id);

        if (dto.getOwnerName() != null && !dto.getOwnerName().trim().isEmpty()) {
            account.setOwnerName(dto.getOwnerName().trim());
        }
        if (dto.getEmail() != null && !dto.getEmail().trim().isEmpty()) {
            account.setEmail(dto.getEmail().trim());
        }
        if (dto.getBalance() != null) {
            account.setBalance(dto.getBalance());
        }
        if (dto.getStatus() != null && !dto.getStatus().trim().isEmpty()) {
            account.setStatus(dto.getStatus().trim());
        }

        return repository.save(account);
    }

    @Override
    public void deleteAccount(Long id) {
        BankAccount account = getAccountById(id);
        repository.delete(account);
    }
}
