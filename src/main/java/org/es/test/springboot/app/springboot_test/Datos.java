package org.es.test.springboot.app.springboot_test;

import java.math.BigDecimal;

import org.es.test.springboot.app.springboot_test.models.Banco;
import org.es.test.springboot.app.springboot_test.models.Cuenta;

public class Datos {
    public static Cuenta crearCuenta001() {
        return new Cuenta(1L, "Andres", new BigDecimal("1000"));
    }
    
    public static Cuenta crearCuenta002() {
        return new Cuenta(2L, "John", new BigDecimal("2000"));
    }

    public static Banco crearBanco() {
        return new Banco(1L, "El banco financiera", 0);
    }
}
