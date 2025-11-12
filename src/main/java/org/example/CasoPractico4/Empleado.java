package org.example.CasoPractico4;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Builder
@Getter
@Setter
@ToString
public class Empleado {
    private String nombre;
    private String departamento;
    private double salario;
    private int edad;
}
