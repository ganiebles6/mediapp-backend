package com.demo.mitocode.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "paciente")
public class Paciente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idPaciente;
	
	@Size(min = 3, max = 100, message = "{nombre.size}")
	@Column(name = "nombres", nullable = false, length = 100)
	private String nombres;
	
	@Size(min = 3, max = 100, message = "{apellido.size}")
	@Column(name = "apellidos", nullable = false, length = 100)
	private String apellidos;
	
	@ManyToOne
	@JoinColumn(name = "id_tipo_documento", nullable = false,
	foreignKey = @ForeignKey(name = "FK_paciente_tipo_documento"))
	private TipoDocumento tipoDocumento;
	
	@Size(min = 5, max = 20, message = "Documento minimo 5 caracteres, máximo 20 caracteres")
	@Column(name = "documento", nullable = false, length = 20)
	private String documento;
	
	@Size(min = 5, max = 100, message = "Direccion minimo 3 caracteres, maximo 150 Caracteres")
	@Column(name = "direccion", nullable = false, length = 100)
	private String direccion;
	
	@Column(name = "telefono", nullable = false, length = 10)
	private String telefono;
	
	@Email
	@Column(name = "email", nullable = false, length = 50)
	private String email;
	
	@Column(name = "estado", nullable = false)
	private boolean estado;
	
	
	public Integer getIdPaciente() {
		return idPaciente;
	}
	public void setIdPaciente(Integer idPaciente) {
		this.idPaciente = idPaciente;
	}
	public String getNombres() {
		return nombres;
	}
	public void setNombres(String nombres) {
		this.nombres = nombres;
	}
	public String getApellidos() {
		return apellidos;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getDocumento() {
		return documento;
	}
	public void setDocumento(String documento) {
		this.documento = documento;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public TipoDocumento getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(TipoDocumento tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}

	
}
