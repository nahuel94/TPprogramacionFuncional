package org.example.CasoPractico1;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Builder
@Setter
@ToString
public class Alumno {
    private String nombre;
    private double nota;
    private String curso;
}
