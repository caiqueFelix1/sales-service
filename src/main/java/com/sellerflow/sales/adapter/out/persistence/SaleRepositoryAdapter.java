package com.sellerflow.sales.adapter.out.persistence;

import com.sellerflow.sales.application.port.out.SaleRepositoryPort;
import com.sellerflow.sales.domain.Sale;
import org.springframework.stereotype.Repository;

@Repository
public class SaleRepositoryAdapter implements SaleRepositoryPort{
    private final SpringDataSaleRepository springDataSaleRepository;

    public SaleRepositoryAdapter(SpringDataSaleRepository springDataSaleRepository){
        this.springDataSaleRepository = springDataSaleRepository;
    }

    @Override
    public Sale save (Sale sale){
        SaleEntity saleEntity = new SaleEntity(
            sale.getId(),
            sale.getSellerId(),
            sale.getAmount(), 
            sale.getStatus(), 
            sale.getCreatedAt()
        );

        springDataSaleRepository.save(saleEntity);

        return sale;
    } 
}
