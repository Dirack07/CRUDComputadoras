package com.mx.Computadoras.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.Computadoras.dominio.Computadoras;

// Esta anotacion indica que esta interface es la responsable de acceder a la BD
@Repository
public interface IComputadorasDao extends CrudRepository<Computadoras, Integer> {

}
