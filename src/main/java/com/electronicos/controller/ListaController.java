package com.electronicos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.electronicos.controller.model.Producto;
import com.electronicos.repository.IMarcaRepository;
import com.electronicos.repository.IProductoRepository;

@Controller
public class ListaController {

	@Autowired
	private IProductoRepository repoProd;
	
	@Autowired
	private IMarcaRepository repoMar;
	
	@GetMapping("/lista")
	public String cargarPaginaLista(Model model) {
		
		model.addAttribute("lstProductos",repoProd.findAll());
		model.addAttribute("lstMarcas",repoMar.findAll());
		
		model.addAttribute("producto", new Producto());
		
		return "listaproducto";
	}

	@GetMapping("/editar/{id_prod}")
	public String editar(@PathVariable int id_prod,
			Model model) {
		Producto p = repoProd.findById(id_prod).get();
		model.addAttribute("producto", p);
		model.addAttribute("lstMarcas",repoMar.findAll());
		model.addAttribute("lstProductos",repoProd.findAll());
		return "listaproducto";
		
	}
	
	@PostMapping("/grabar")
	public String grabar(@ModelAttribute Producto producto, Model model) {
		try {
			repoProd.save(producto);
			model.addAttribute("mensaje", "Registro OK ");
			model.addAttribute("cssmensaje", "alert alert-success");
		} catch (Exception e) {
			model.addAttribute("mensaje", "Error al registrar");
			model.addAttribute("cssmensaje", "alert alert-danger");
				}
		return "listaproducto";
	}
	
}
