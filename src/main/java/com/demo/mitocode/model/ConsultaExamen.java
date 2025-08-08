package com.demo.mitocode.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "consulta_examen")
public class ConsultaExamen {
	
    @EmbeddedId
    private ConsultaExamenPK id;

    public ConsultaExamenPK getId() {
        return id;
    }

    public void setId(ConsultaExamenPK id) {
        this.id = id;
    }

    // Accesores delegados (opcional pero útil)
    public Consulta getConsulta() {
        return id.getConsulta();
    }

    public Examen getExamen() {
        return id.getExamen();
    }
	
	
}
