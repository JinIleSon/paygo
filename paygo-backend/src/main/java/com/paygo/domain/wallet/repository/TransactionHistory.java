package com.paygo.domain.wallet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionHistory extends JpaRepository<TransactionHistory, Long> {
}
