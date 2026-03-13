package com.example.shopsmart.controller;

import com.example.shopsmart.entity.Producto;
import com.example.shopsmart.entity.Stock;
import com.example.shopsmart.service.InventarioService;
import com.example.shopsmart.repository.StockRepository;
import com.example.shopsmart.repository.ProductoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventario")
public class InventarioController {

    private final InventarioService inventarioService;
    private final StockRepository stockRepository;
    private final ProductoRepository productoRepository;

    public InventarioController(InventarioService inventarioService, StockRepository stockRepository, ProductoRepository productoRepository) {
        this.inventarioService = inventarioService;
        this.stockRepository = stockRepository;
        this.productoRepository = productoRepository;
    }

    @GetMapping
    public List<Stock> obtenerInventario() {
        return inventarioService.obtenerInventario();
    }
@PutMapping("/stock/descontar")
public Stock descontarStock(Long productoId, Long almacenId, Integer cantidad) {

    Stock stock = stockRepository
            .findByProducto_IdProductoAndAlmacen_IdAlmacen(productoId, almacenId)
            .orElseThrow(() -> new RuntimeException("Stock no encontrado"));

    if (stock.getCantidad() < cantidad) {
        throw new RuntimeException("Stock insuficiente");
    }

    stock.setCantidad(stock.getCantidad() - cantidad);

    if (stock.getCantidad() == 0) {

        Producto producto = stock.getProducto();
        producto.setDisponible(false);

        productoRepository.save(producto);
    }

    return stockRepository.save(stock);
}
}