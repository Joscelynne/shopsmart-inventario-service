package com.example.shopsmart.controller;

import com.example.shopsmart.entity.Stock;
import com.example.shopsmart.entity.Producto;
import com.example.shopsmart.entity.Almacen;
import com.example.shopsmart.repository.StockRepository;
import com.example.shopsmart.repository.ProductoRepository;
import com.example.shopsmart.repository.AlmacenRepository;

import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/stock")
public class StockController {

    private final StockRepository stockRepository;
    private final ProductoRepository productoRepository;
    private final AlmacenRepository almacenRepository;

    public StockController(StockRepository stockRepository,
                           ProductoRepository productoRepository,
                           AlmacenRepository almacenRepository) {
        this.stockRepository = stockRepository;
        this.productoRepository = productoRepository;
        this.almacenRepository = almacenRepository;
    }

    @PostMapping
    public Stock crearStock(@RequestParam Long productoId,
                            @RequestParam Long almacenId,
                            @RequestParam Integer cantidad) {

        // Validar stock negativo
        if (cantidad < 0) {
            throw new RuntimeException("La cantidad no puede ser negativa");
        }

        // Validar producto existente
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        // Validar almacén existente
        Almacen almacen = almacenRepository.findById(almacenId)
                .orElseThrow(() -> new RuntimeException("Almacén no encontrado"));

        // Buscar si ya existe stock para ese producto en ese almacén
        Optional<Stock> stockExistente = stockRepository.findByProducto_IdProductoAndAlmacen_IdAlmacen(productoId, almacenId);

        if (stockExistente.isPresent()) {

            // actualizar stock automáticamente
            Stock stock = stockExistente.get();
            stock.setCantidad(stock.getCantidad() + cantidad);

            return stockRepository.save(stock);

        } else {

            // crear nuevo registro
            Stock stock = new Stock();
            stock.setProducto(producto);
            stock.setAlmacen(almacen);
            stock.setCantidad(cantidad);

            return stockRepository.save(stock);
        }
    }
}