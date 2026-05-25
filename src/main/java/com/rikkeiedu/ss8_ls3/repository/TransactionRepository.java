package com.rikkeiedu.ss8_ls3.repository;

import com.rikkeiedu.ss8_ls3.entity.Transaction;

import org.springframework.data.jpa.repository.JpaRepository;

public interface
TransactionRepository
        extends JpaRepository<
        Transaction,
        Long> {
}