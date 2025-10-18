package com.kartheek.librarySystem.service;

import com.kartheek.librarySystem.entity.BorrowRecord;
import com.kartheek.librarySystem.repository.BorrowRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BorrowService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    public List<BorrowRecord> getAllBorrowRecords() {
        return borrowRecordRepository.findAll();
    }

    public Optional<BorrowRecord> getBorrowRecordById(Long id) {
        return borrowRecordRepository.findById(id);
    }

    public BorrowRecord addBorrowRecord(BorrowRecord record) {
        return borrowRecordRepository.save(record);
    }

    public BorrowRecord updateBorrowRecord(Long id, BorrowRecord updatedRecord) {
        if (borrowRecordRepository.existsById(id)) {
            updatedRecord.setId(id);
            return borrowRecordRepository.save(updatedRecord);
        }
        return null;
    }

    public void deleteBorrowRecord(Long id) {
        borrowRecordRepository.deleteById(id);
    }
}
