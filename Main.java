/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Selecciona tipo de lista: 1) Simple 2) Doble 3) Circular");
        int tipoLista = Integer.parseInt(reader.readLine());
        boolean isDouble = tipoLista == 2;
        boolean isCircular = tipoLista == 3;

        LinkedList lista = new LinkedList(isDouble, isCircular);
        ObjectStore store = new ObjectStore(100); // capacidad máxima

        while (true) {
            System.out.println("\nOperaciones: 1) Insertar 2) Eliminar 3) Buscar 4) Mostrar 5) Salir");
            int op = Integer.parseInt(reader.readLine());

            if (op == 5) break;

            Object dato = null;

            if (op == 1) {
                System.out.println("Tipo de dato: 1) Entero 2) Cadena 3) Arreglo 4) Usuario");
                int tipoDato = Integer.parseInt(reader.readLine());
                dato = DataTypeExamples.createExample(tipoDato);

                if (store.add(dato)) {
                    lista.insert(dato);
                } else {
                    System.out.println("⚠️ El elemento ya existe. No se insertará duplicado.");
                }

            } else if (op == 2 || op == 3) {
                if (store.getSize() == 0) {
                    System.out.println("⚠️ No hay elementos almacenados.");
                    continue;
                }

                System.out.println("Selecciona el índice del elemento:");
                store.listItems();
                int index = Integer.parseInt(reader.readLine());
                dato = store.get(index);

                if (dato == null) {
                    System.out.println("Índice inválido.");
                    continue;
                }

                if (op == 2) {
                    System.out.println(lista.delete(dato) ? "Eliminado" : "No encontrado");
                } else {
                    System.out.println(lista.search(dato) ? "Encontrado" : "No encontrado");
                }

            } else if (op == 4) {
                lista.display();
            } else {
                System.out.println("Opción inválida.");
            }
        }
    }
}



