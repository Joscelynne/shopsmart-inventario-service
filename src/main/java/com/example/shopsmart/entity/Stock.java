package com.example.shopsmart.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "stock", uniqueConstraints = @UniqueConstraint(columnNames = {"producto_id", "almacen_id"}))
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto; // Relación real al objeto Producto

    @ManyToOne
    @JoinColumn(name = "almacen_id")
    private Almacen almacen;   // Relación real al objeto Almacen

    private Integer cantidad;
}