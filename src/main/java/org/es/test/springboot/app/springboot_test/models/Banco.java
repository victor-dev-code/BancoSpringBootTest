package org.es.test.springboot.app.springboot_test.models;

import jakarta.persistence.*;

@Entity
@Table(name = "bancos")
public class Banco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @Column(name = "total_transferencias")
    private int totalPreferencia;
    
    public Banco() {
    }
    
    public Banco(Long id, String nombre, int totalPreferencia) {
        this.id = id;
        this.nombre = nombre;
        this.totalPreferencia = totalPreferencia;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getTotalPreferencia() {
        return totalPreferencia;
    }
    public void setTotalPreferencia(int totalPreferencia) {
        this.totalPreferencia = totalPreferencia;
    }
    
    
}
