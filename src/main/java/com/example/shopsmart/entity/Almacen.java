package com.example.shopsmart.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "almacen")
public class Almacen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAlmacen;

    private String direccion;

@ManyToOne
@JoinColumn(name = "comuna_id")
private Comuna comuna; // En lugar de Long comunaId

}
