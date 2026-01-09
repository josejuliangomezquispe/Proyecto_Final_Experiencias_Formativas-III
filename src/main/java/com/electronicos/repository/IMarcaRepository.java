package com.electronicos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.electronicos.controller.model.Marca;

@Repository
public interface IMarcaRepository extends
					JpaRepository<Marca, Integer>{

}
