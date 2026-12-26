package com.mycompany.excepcionespoo22;

public class ConversionMultiCatch {
    public static void main(String[] args) {
        String texto = "abc"; // Cambia a null para probar NullPointerException

        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("Error: El valor ingresado no es un entero válido.");
        }
    }
}
