package com.electronicos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.electronicos.controller.model.Empleado;

@Repository
public interface IUsuarioRepository extends 
		JpaRepository<Empleado, Integer>{
	Empleado findByLoginAndClave(String Login, String Clave );
	
}
