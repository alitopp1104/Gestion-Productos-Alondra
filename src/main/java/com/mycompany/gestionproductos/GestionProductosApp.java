/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionproductos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author alo11
 */
public class GestionProductosApp {

    private List<Producto> inventario = new ArrayList<>();
    private Runnable mostrarCatalogo;
    private Runnable calcularEstadisticas;
    private Runnable calcularDescuento;

    public void inicializarInventario() {

    }

    public void ejecutarOperacion(String titulo, Runnable operacion) {
        System.out.println("OPERACIÓN A REALIZAR: " +  titulo);
        operacion.run();
    }

    public static void main(String args[]) {
        GestionProductosApp productos = new GestionProductosApp();
        productos.inicializarInventario();

        productos.mostrarCatalogo = () -> {
            productos.inventario.stream()
                    .forEach(p -> System.out.println(p));
        };

        productos.calcularEstadisticas = () -> {
            // Precio promedio de los productos disponibles
            double precioPromedio = productos.inventario.stream()
                    .filter(Producto::isDisponible)
                    .mapToDouble(Producto::getPrecio)
                    .average()
                    .orElse(0.0);

            // Total de productos en stock (suma del stock)
            int totalStock = productos.inventario.stream()
                    .mapToInt(Producto::getStock)
                    .sum();

            // Producto más caro
            Producto masCaro = productos.inventario.stream()
                    .max(Comparator.comparingDouble(Producto::getPrecio))
                    .orElse(null);

            // Producto más barato
            Producto masBarato = productos.inventario.stream()
                    .min(Comparator.comparingDouble(Producto::getPrecio))
                    .orElse(null);

        };

        productos.calcularDescuento = () -> {

            String categoriaDescuento = "Electrónica";
            double descuento = 0.10; 

            productos.inventario.stream()
                    .filter(p -> p.getCategoria().equalsIgnoreCase(categoriaDescuento))
                    .forEach(p -> {
                        double nuevoPrecio = p.getPrecio() * (1 - descuento);
                        p.setPrecio(nuevoPrecio);
                    });

           };

    }
}
