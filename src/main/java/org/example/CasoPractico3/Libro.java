package org.example.CasoPractico3;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Builder
@Getter
@Setter
@ToString
public class Libro {
    private String titulo;
    private String autor;
    private int paginas;
    private double precio;
}
