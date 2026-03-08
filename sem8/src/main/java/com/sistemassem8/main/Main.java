package com.sistemassem8.main;

import java.util.Scanner;

import com.sistemassem8.dao.ProductoDAO;
import com.sistemassem8.model.Producto;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Registrar producto");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();

        Producto producto = new Producto(nombre, cantidad);
        ProductoDAO dao = new ProductoDAO();
        dao.registrarProducto(producto);

        System.out.println("Producto registrado.");
        scanner.close();
    }
}
