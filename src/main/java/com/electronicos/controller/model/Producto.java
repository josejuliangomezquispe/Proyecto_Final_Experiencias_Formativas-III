package com.electronicos.controller.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "TB_PRODUCTOS")
@Data
public class Producto {
	@Id
	private int id_prod;
	private String nom_prod;
	private String des_prod;
	private int stock_prod;
	private double precio;
	private int id_mar;
	
	@ManyToOne
	@JoinColumn(name ="id_mar",
			insertable = false, updatable =false)
	private Marca objMarca;
}
