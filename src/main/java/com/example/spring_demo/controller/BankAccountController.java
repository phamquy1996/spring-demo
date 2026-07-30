package com.example.spring_demo.controller;

import com.example.spring_demo.dto.ApiResponse;
import com.example.spring_demo.dto.CreateAccountDto;
import com.example.spring_demo.dto.UpdateAccountDto;
import com.example.spring_demo.entity.BankAccount;
import com.example.spring_demo.service.BankAccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")
public class BankAccountController {

    private final BankAccountService service;

    public BankAccountController(BankAccountService service) {
        this.service = service;
    }

    // 1. CREATE: Tạo tài khoản mới
    @PostMapping
    public ResponseEntity<ApiResponse<BankAccount>> createAccount(@RequestBody CreateAccountDto dto) {
        BankAccount created = service.createAccount(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Tạo tài khoản ngân hàng thành công", created));
    }

    // 2. READ ALL: Lấy danh sách tất cả tài khoản
    @GetMapping
    public ResponseEntity<ApiResponse<List<BankAccount>>> getAllAccounts() {
        List<BankAccount> accounts = service.getAllAccounts();
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách tài khoản thành công", accounts));
    }

    // 3. READ ONE: Lấy chi tiết 1 tài khoản theo ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BankAccount>> getAccountById(@PathVariable Long id) {
        BankAccount account = service.getAccountById(id);
        return ResponseEntity.ok(ApiResponse.success("Lấy chi tiết tài khoản thành công", account));
    }

    // 4. UPDATE: Cập nhật tài khoản theo ID
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BankAccount>> updateAccount(
            @PathVariable Long id,
            @RequestBody UpdateAccountDto dto) {
        BankAccount updated = service.updateAccount(id, dto);
        return ResponseEntity.ok(ApiResponse.success("Cập nhật thông tin tài khoản thành công", updated));
    }

    // 5. DELETE: Xóa tài khoản theo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAccount(@PathVariable Long id) {
        service.deleteAccount(id);
        return ResponseEntity.ok(ApiResponse.success("Đã xóa tài khoản ID = " + id + " thành công", null));
    }
}
