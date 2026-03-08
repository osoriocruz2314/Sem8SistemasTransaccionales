package com.sistemassem8.reportes.main;

import java.util.List;

import com.sistemassem8.reportes.dao.ProductoDAO;
import com.sistemassem8.reportes.model.Producto;

public class Main {
    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();
        List<Producto> productos = dao.obtenerProductos();

        System.out.println("Lista de productos:");
        for (Producto p : productos) {
            System.out.println(p.getNombre() + " - " + p.getCantidad());
        }
    }
}
