package com.mycompany.excepcionespoo22;

public class ArregloFinally {
    public static void main(String[] args) {
        String[] elementos = {"Java", "Python", "C#"};

        try {
            System.out.println("Elemento en índice 5: " + elementos[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: El índice no existe en el arreglo.");
        } finally {
            System.out.println("Operación de lectura finalizada");
        }
    }
}