package com.demo.mitocode.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "detalle_consulta")
public class DetalleConsulta {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idDetalleConsulta;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "id_consulta", nullable = false,
	foreignKey = @ForeignKey(name = "FK_detalle_consulta_consulta"))
	private Consulta consulta;
	
	@Column(name = "tratamiento", length = 300, nullable = false)
	private String tratamiento;

	public Integer getIdDetalleConsulta() {
		return idDetalleConsulta;
	}

	public void setIdDetalleConsulta(Integer idDetalleConsulta) {
		this.idDetalleConsulta = idDetalleConsulta;
	}

	public Consulta getConsulta() {
		return consulta;
	}

	public void setConsulta(Consulta consulta) {
		this.consulta = consulta;
	}

	public String getTratamiento() {
		return tratamiento;
	}

	public void setTratamiento(String tratamiento) {
		this.tratamiento = tratamiento;
	}
	
	
	
}
