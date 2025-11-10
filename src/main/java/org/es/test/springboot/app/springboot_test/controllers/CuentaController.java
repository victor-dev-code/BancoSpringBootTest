package org.es.test.springboot.app.springboot_test.controllers;

import org.es.test.springboot.app.springboot_test.models.Cuenta;
import org.es.test.springboot.app.springboot_test.models.TransaccionDTO;
import org.es.test.springboot.app.springboot_test.services.CuentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import static org.springframework.http.HttpStatus.*;

import java.time.LocalDate;
import java.util.*;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {
    @Autowired
    private CuentaService cuentaService;

    @GetMapping
    @ResponseStatus(OK)
    public List<Cuenta> listar() {
        return cuentaService.findAll();
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public Cuenta guardar(@RequestBody Cuenta cuenta) {
        return cuentaService.save(cuenta);
    }
    
    

    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable Long id) {
        Cuenta cuenta = null;
        try {
            cuenta = cuentaService.findById(id);
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cuenta);
    }

    @PostMapping("/transferir")
    public ResponseEntity<?> transferir(@RequestBody TransaccionDTO dto) {
        Map<String, Object> response = new HashMap<>();
        try {
            cuentaService.transferir(dto.getCuentaOrigenId()
                , dto.getCuentaDestinoId()
                , dto.getMonto(), dto.getBancoId());        
            
            response.put("date", LocalDate.now().toString());
            response.put("status", "Ok");
            response.put("mensaje", "¡Transferencia realizada con exito!");
            response.put("transaccion", dto);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            response.put("mensaje", "Error interno: " + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        cuentaService.deleteById(id);
    }
    
}
