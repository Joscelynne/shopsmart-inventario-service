package com.example.shopsmart.service;

import com.example.shopsmart.entity.Stock;
import com.example.shopsmart.repository.StockRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventarioService {

    private final StockRepository stockRepository;

    public InventarioService(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public List<Stock> obtenerInventario() {
        return stockRepository.findAll();
    }

    public Stock descontarStock(Long productoId, Long almacenId, Integer cantidad) {

    Stock stock = stockRepository
            .findByProducto_IdProductoAndAlmacen_IdAlmacen(productoId, almacenId)
            .orElseThrow(() -> new RuntimeException("Stock no encontrado"));

    if (stock.getCantidad() < cantidad) {
        throw new RuntimeException("Stock insuficiente");
    }

    stock.setCantidad(stock.getCantidad() - cantidad);

    return stockRepository.save(stock);
}
}