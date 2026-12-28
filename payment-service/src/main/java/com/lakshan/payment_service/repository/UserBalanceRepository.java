package com.lakshan.payment_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lakshan.payment_service.entity.UserBalance;

public interface UserBalanceRepository extends JpaRepository<UserBalance, Integer>{
    

}
