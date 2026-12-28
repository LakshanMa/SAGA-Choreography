package com.lakshan.payment_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lakshan.payment_service.entity.UserTransaction;

public interface UserTransactionRepository extends JpaRepository <UserTransaction, Integer>{

}
