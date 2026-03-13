package com.example.shopsmart.controller;

import com.example.shopsmart.entity.Almacen;
import com.example.shopsmart.repository.AlmacenRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/almacenes")
public class AlmacenController {

    private final AlmacenRepository almacenRepository;

    public AlmacenController(AlmacenRepository almacenRepository) {
        this.almacenRepository = almacenRepository;
    }

    @PostMapping
    public Almacen crearAlmacen(@RequestBody Almacen almacen) {
        return almacenRepository.save(almacen);
    }
}