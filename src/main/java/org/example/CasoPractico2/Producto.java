package org.example.CasoPractico2;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Builder
@Getter
@Setter
@ToString
public class Producto {
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;
}
