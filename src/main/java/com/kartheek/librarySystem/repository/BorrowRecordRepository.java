package com.kartheek.librarySystem.repository;

import com.kartheek.librarySystem.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {}
