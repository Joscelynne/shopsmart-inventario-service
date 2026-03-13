package com.example.shopsmart.repository;

import com.example.shopsmart.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, Long> {

Optional<Stock> findByProducto_IdProductoAndAlmacen_IdAlmacen(Long productoId, Long almacenId);
}