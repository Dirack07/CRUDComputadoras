package com.mx.Computadoras.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Computadoras.dominio.Computadoras;
import com.mx.Computadoras.service.IComputadorasService;

//Convierte la clase en un controlador de tipo REST
@RestController

//Define la ruta de acceso a la clase controladora
@RequestMapping(path = "/api/Compu")
public class ComputadorasWS {
	
	@Autowired
	private IComputadorasService service;
	
	/*
	 * URL: protocolo://host:puerto/Path
	 * 
	 * Path: RequestMapping/endpoint 
	 * 
	 * URL: protocolo://host:puerto/RequestMapping/endpoint
	 * 
	 * URL: http://localhost:8001/api/Compu/listar
	 */
	
	//ANotacion que indica el tipo de metodo http que lo consume y define el endpoint del metodo controlador
	@GetMapping(value = "listar")
	public List<Computadoras> listar(){
		return service.listar();
	}
	
	/*
	 * Serializacion: Java -> JSON
	 * Desceralizacion: JSON -> Java
	 * 
	 * @RequestBody descerailiza el cuerpo de la peticion (JSON) a un objeto en Java
	 * Spring hace la serailizacion en forma automatica
	 */
	@PostMapping(value = "guardar")
	public Computadoras guardar(@RequestBody Computadoras compu){
		return service.guardar(compu);
	}
	
	@PutMapping(value = "editar")
	public Computadoras editar(@RequestBody Computadoras compu) {
		return service.editar(compu);
	}
	
	@GetMapping(value = "buscar/{id}")
	//@PathVariable obtiene el valor directamente de la URL en la peticion
	public Computadoras buscar(@PathVariable int id) {
		return service.buscar(id);
	}
	
	@DeleteMapping(value = "eliminar/{id}") 
	public void eliminar(@PathVariable int id){
		service.eliminar(id);
	}
	
	
	
	

}
