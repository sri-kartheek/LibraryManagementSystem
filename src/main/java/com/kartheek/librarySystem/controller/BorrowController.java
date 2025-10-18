package com.kartheek.librarySystem.controller;

import com.kartheek.librarySystem.entity.BorrowRecord;
import com.kartheek.librarySystem.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/borrow-records")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @GetMapping
    public List<BorrowRecord> getAllBorrowRecords() {
        return borrowService.getAllBorrowRecords();
    }

    @GetMapping("/{id}")
    public Optional<BorrowRecord> getBorrowRecordById(@PathVariable Long id) {
        return borrowService.getBorrowRecordById(id);
    }

    @PostMapping
    public BorrowRecord addBorrowRecord(@RequestBody BorrowRecord record) {
        return borrowService.addBorrowRecord(record);
    }

    @PutMapping("/{id}")
    public BorrowRecord updateBorrowRecord(@PathVariable Long id, @RequestBody BorrowRecord updatedRecord) {
        return borrowService.updateBorrowRecord(id, updatedRecord);
    }

    @DeleteMapping("/{id}")
    public void deleteBorrowRecord(@PathVariable Long id) {
        borrowService.deleteBorrowRecord(id);
    }
}
