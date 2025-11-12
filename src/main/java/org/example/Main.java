package org.example;

import org.example.CasoPractico1.Alumno;
import org.example.CasoPractico2.Producto;
import org.example.CasoPractico3.Libro;
import org.example.CasoPractico4.Empleado;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Alumno> alumnos = List.of(
                Alumno.builder()
                        .nombre("Ana")
                        .nota(8.5)
                        .curso("Matematica")
                        .build(),
                Alumno.builder()
                        .nombre("Juan")
                        .nota(7.5)
                        .curso("Matematica")
                        .build(),
                Alumno.builder()
                        .nombre("Pedro")
                        .nota(7.5)
                        .curso("Fisica")
                        .build(),
                Alumno.builder()
                        .nombre("Felipe")
                        .nota(6)
                        .curso("Lengua")
                        .build(),
                Alumno.builder()
                        .nombre("Federico")
                        .nota(8.5)
                        .curso("Lengua")
                        .build()
        );

        //Obtener los nombres de los alumnos aprobados
        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .toList();
        System.out.println(aprobados);

        //Calcular el promedio general de notas
        double promedio = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0);
        System.out.println(String.format("%.2f",promedio));

        //Agrupar alumnos por curso
        Map<String, List<Alumno>> alumnoPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println(alumnoPorCurso);

        //Obtener los 3 mejores promedios
        List<Alumno> top3 = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .toList();
        System.out.println(top3);
        System.out.println("-----CASO PRACTICO 2-----");
        List<Producto> productos = List.of(
                Producto.builder()
                        .nombre("Auriculares")
                        .categoria("Electonica")
                        .precio(150)
                        .stock(15)
                        .build(),
                Producto.builder()
                        .nombre("Mouse")
                        .categoria("Electonica")
                        .precio(45.0)
                        .stock(30)
                        .build(),
                Producto.builder()
                        .nombre("Teclado")
                        .categoria("Electonica")
                        .precio(180)
                        .stock(8)
                        .build(),
                Producto.builder()
                        .nombre("Silla gamer")
                        .categoria("Mubles")
                        .precio(150)
                        .stock(15)
                        .build(),
                Producto.builder()
                        .nombre("Lampara")
                        .categoria("Muebles")
                        .precio(85)
                        .stock(20)
                        .build(),
                Producto.builder()
                        .nombre("Lampara")
                        .categoria("Libro Java")
                        .precio(85)
                        .stock(30)
                        .build()
        );
        //Listar los productos con precio mayor a 100, ordenados por precio descendentes.
        List<Producto> caros = productos.stream()
                .filter(p->p.getPrecio()>100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .toList();
        System.out.println("1) Productos > 1");
        caros.forEach(System.out::println);
        //Agrupar producto por categoria y calcular el stock.
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));
        System.out.println("\n2) Stock por categoría:");
        stockPorCategoria.forEach((cat, stk) -> System.out.println(cat + ": " + stk));
        //Generar un String separando con ";" cada producto que contenga nombre y precio, usando map + collect(joining).
        String listado = productos.stream()
                .map(p -> String.format("%s $%.2f", p.getNombre(), p.getPrecio()))
                .collect(Collectors.joining(";"));
        System.out.println("\n3) String con nombre y precio:");
        System.out.println(listado);
        // 4.a) promedio general
        double promedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)                                     // Intermedia -> DoubleStream
                .average()                                                            // Terminal -> OptionalDouble
                .orElse(0.0);
        System.out.printf("\n4.a) Promedio general: %.2f%n", promedioGeneral);

        // 4.b) promedio por categoria
        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));
        System.out.println("\n4.b) Promedio por categoría:");
        promedioPorCategoria.forEach((cat, avg) -> System.out.printf("%s: %.2f%n", cat, avg));
        System.out.println("-----CASO PRACTICO 3-----");
        List<Libro> libros = List.of(
                Libro.builder().titulo("El Quijote").autor("Cervantes").paginas(500).precio(1200).build(),
                Libro.builder().titulo("Java Avanzado").autor("Martínez").paginas(350).precio(800).build(),
                Libro.builder().titulo("Cuentos").autor("Borges").paginas(200).precio(600).build(),
                Libro.builder().titulo("Lógica").autor("Martínez").paginas(450).precio(900).build()
        );
        // 1) Libros con más de 300 páginas, ordenados alfabéticamente
        List<String> titulos = libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .toList();
        System.out.println("1) Libros con más de 300 páginas:");
        titulos.forEach(System.out::println);
        // 2) Promedio de páginas
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0);
        System.out.printf("%n2) Promedio de páginas: %.2f%n", promedioPaginas);

        // 3) Agrupar por autor y contar libros
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()
                ));
        System.out.println("\n3) Libros por autor:");
        librosPorAutor.forEach((autor, cant) -> System.out.println(autor + ": " + cant));

        // 4) Libro más caro
        libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio))
                .ifPresent(l -> System.out.println("\n4) Libro más caro: " + l));

        System.out.println("-----CASO PRACTICO 4-----");
        List<Empleado> empleados = List.of(
                Empleado.builder().nombre("Ana").departamento("Ventas").salario(2500).edad(30).build(),
                Empleado.builder().nombre("Luis").departamento("TI").salario(3000).edad(25).build(),
                Empleado.builder().nombre("María").departamento("TI").salario(1800).edad(28).build(),
                Empleado.builder().nombre("Pedro").departamento("RRHH").salario(2200).edad(22).build()
        );
        // 1) Empleados con salario > 2000, ordenados por salario desc
        List<Empleado> bienPagos = empleados.stream()
                .filter(e -> e.getSalario() > 2000)                               // Intermedia
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed()) // Intermedia
                .toList();                                                        // Terminal
        System.out.println("1) Empleados con salario > 2000:");
        bienPagos.forEach(System.out::println);

        // 2) Salario promedio general
        double promedioSalario = empleados.stream()
                .mapToDouble(Empleado::getSalario)                               // Intermedia
                .average()                                                       // Terminal
                .orElse(0);
        System.out.printf("%n2) Promedio salario: %.2f%n", promedioSalario);

        // 3) Agrupar por departamento y sumar salarios
        Map<String, Double> sumaSalarios = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,                                   // clave: depto
                        Collectors.summingDouble(Empleado::getSalario)               // downstream
                ));                                                              // Terminal
        System.out.println("\n3) Total salarios por depto:");
        sumaSalarios.forEach((depto, total) -> System.out.printf("%s: %.2f%n", depto, total));

        // 4) Nombres de los 2 empleados más jóvenes
        List<String> jovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))              // Intermedia
                .limit(2)                                                        // Intermedia
                .map(Empleado::getNombre)                                        // Intermedia
                .toList();                                                       // Terminal
        System.out.println("\n4) 2 empleados más jóvenes:");
        jovenes.forEach(System.out::println);
    }
}