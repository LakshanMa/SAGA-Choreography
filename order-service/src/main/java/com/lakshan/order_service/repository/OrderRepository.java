package com.lakshan.order_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lakshan.order_service.entity.PurchaseOrder;

public interface OrderRepository extends JpaRepository<PurchaseOrder, Integer>{
    

}
