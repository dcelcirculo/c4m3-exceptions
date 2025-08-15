package com.devsenior.cgil;

// Esta clase es para crear mis Excepciones personalizadas. Debe extender de Exception. Se crea porque son Exceptions que no aparecen dentro de las que ya existen pero necesitan ser atrapadas.
public class SaldoInsufienteException extends Exception {

    public SaldoInsufienteException(String mensaje) {
        super(mensaje);
    }
}
