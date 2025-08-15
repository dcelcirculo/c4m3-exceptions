package com.devsenior.cgil;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
    public static void main(String[] args) throws SaldoInsufienteException {
        // int a = 12;
        // int b = 0;

        // System.out.println(a / b);

        CuentaBancaria cuenta = new CuentaBancaria(100);

        cuenta.Retirar(20);

        // Si no uso el throw en la firma del método, puedo hacerlo con el try/catch
        // como se muestra en el código comentado acá abajo.
        // try {
        // cuenta.Retirar(20);
        // } catch (SaldoInsufienteException e) {
        // // TODO Auto-generated catch block
        // e.printStackTrace();
        // }
    }

    private static void ejemplo1() {

    }

    private static void ejemplo2() {
        // El try/catch funciona como un if. Si se ejecuta el try, no se ejecutará el
        // catch
        try {
            String texto = "abc";
            int numero = Integer.parseInt(texto); // Acá lanza la Exception NumberFormat

            int resultado = 10 / 0;

            int[] arreglo = { 1, 2, 3 };
            System.out.println(arreglo[5]);

            FileReader archivo = new FileReader("archivo.txt");

        } catch (NumberFormatException e) {
            System.out.println("Error en el formato del numero." + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Error de división por cero." + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Indice fuera de los límites del arreglo.");
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado");
        }
        // finally {
        // System.out.println("Bloque finally ejecutado.");
        // }

        System.out.println("Fin del programa.");

    }
}