package org.es.test.springboot.app.springboot_test.services;

import java.math.BigDecimal;
import java.util.List;

import org.es.test.springboot.app.springboot_test.models.Cuenta;

public interface CuentaService {
    List<Cuenta> findAll();
    Cuenta save(Cuenta cuenta);
    Cuenta findById(Long id);
    void deleteById(Long id);
    int revisarTotalTransferencias(Long bancoId);
    BigDecimal revisatSaldo(Long cuentaId);
    void transferir(Long numCuentaOrigen, Long numCuentaDestino, BigDecimal monto, Long bancoId);
}
