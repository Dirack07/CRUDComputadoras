package com.mx.Computadoras.dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity //Esta anotacion indica indica que la clase sera una entidad de persistencia es decir que se va a guardar en la BD

@Table(name = "COMPUTADORAS_BD") //Anotacion que especifica el nombre que tendra la tabla en la BD

public class Computadoras {

	@Id //Define la Pk
	private int id;
	//Indica el nombre de la columna en la tabla de la BD
	@Column(name = "MARCA")
	private String marca;
	@Column(name = "MODELO")
	private String modelo;
	@Column(name = "RAM")
	private int ram;
	@Column(name="PRECIO")
	private double precio;
	
	public Computadoras(int id, String marca, String modelo, int ram, double precio) {
		super();
		this.id = id;
		this.marca = marca;
		this.modelo = modelo;
		this.ram = ram;
		this.precio = precio;
	}

	public Computadoras() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return "Computadoras [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", ram=" + ram + ", precio="
				+ precio + "]";
	}

}
