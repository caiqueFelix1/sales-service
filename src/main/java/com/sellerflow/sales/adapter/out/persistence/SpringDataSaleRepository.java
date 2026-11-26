package com.sellerflow.sales.adapter.out.persistence;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository; 


public interface SpringDataSaleRepository extends JpaRepository<SaleEntity, UUID>{
}
