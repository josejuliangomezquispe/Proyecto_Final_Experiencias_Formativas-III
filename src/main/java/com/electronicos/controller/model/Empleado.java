package com.electronicos.controller.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "TB_EMPLEADO")
@Data
public class Empleado {
	@Id
	private int COD_EMPLEADO;
	private String NOM_EMPLEADO;
	private String APE_EMPLEADO;
	@Column(name = "LOGIN_EMPLEADO")
	private String login;
	@Column(name = "CLAVE_EMPLEADO")
	private String clave;
}
