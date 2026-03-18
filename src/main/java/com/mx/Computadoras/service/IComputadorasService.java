package com.mx.Computadoras.service;

import com.mx.Computadoras.dominio.Computadoras;
import java.util.List;

public interface IComputadorasService {

	public Computadoras guardar(Computadoras compu);
	public Computadoras editar(Computadoras compu);
	public Computadoras buscar(int id);
	public void eliminar(int id);
	public List<Computadoras> listar();
	
}
