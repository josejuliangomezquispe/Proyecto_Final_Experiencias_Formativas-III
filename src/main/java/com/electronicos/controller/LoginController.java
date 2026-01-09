package com.electronicos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.electronicos.controller.model.Empleado;
import com.electronicos.repository.IUsuarioRepository;

@Controller
public class LoginController {
	@Autowired
	private IUsuarioRepository repoUsu;
	
	@GetMapping("/login")
	public String abrirPagLogin() {
		
		return "login";
	}
	
	
	@PostMapping("/login")
	
	public String guardarLogin(
			
			@RequestParam(name= "txtUsuario") String login,
			
			@RequestParam(name= "txtClave") String clave,
			
			Model model) {
		System.out.println(login + " " + clave);
		
		Empleado e = repoUsu.findByLoginAndClave(login, clave);
		System.out.println(e);
		if (e !=null) {
			
			model.addAttribute("mensaje", "Bienvenido " + e.getNOM_EMPLEADO());
			model.addAttribute("cssmensaje", "alert alert-success");
			return "menu";
		} else {
			model.addAttribute("mensaje", "Error de inicio de sesión");
			model.addAttribute("cssmensaje", "alert alert-danger");
			return "login";
		}
		
	}
	
			

	
}
