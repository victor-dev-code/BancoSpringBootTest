package org.es.test.springboot.app;

import java.math.BigDecimal;
import java.util.Optional;

import org.es.test.springboot.app.springboot_test.models.Cuenta;
import org.es.test.springboot.app.springboot_test.models.Banco;

public class Datos {
    
    public static Optional<Cuenta> crearCuenta001() {
        return Optional.of(new Cuenta(1L, "Andres", new BigDecimal("1000")));
    }
    
    public static Optional<Cuenta> crearCuenta002() {
        return Optional.of(new Cuenta(2L, "John", new BigDecimal("2000")));
    }

    public static Optional<Banco> crearBanco() {
        return Optional.of(new Banco(1L, "El banco financiera", 0));
    }

}
