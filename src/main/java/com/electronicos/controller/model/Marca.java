package com.electronicos.controller.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="TB_MARCA")
@Data
public class Marca {
	@Id
	private int id_mar;
	private String nom_mar;
	private String ruc;
}

