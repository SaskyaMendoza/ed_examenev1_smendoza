package org.cuatrovientos.componentes;

import java.util.Objects;

public class ComponentesPc {
	
	private String codigoReferencia;
	private String modelo;
	private String categoria;
	private double precioBase;
	private int stock;
	private boolean reacondicionado;
	
	//Adicionales
	private double total;
	private int meses;
	
	
	
	//Constructores
	
	public ComponentesPc() {
		this.categoria = "PLACA";
		this.precioBase = 0;
		this.stock = 0;
		this.reacondicionado = false;
		
	}
	
	public ComponentesPc(String codigo, String modelo, String categoria, double precioBase, int stock, boolean reacondicionado) {
		
		this.codigoReferencia = codigo;
		this.modelo = modelo;
		this.categoria = categoria;
		this.precioBase = precioBase;
		this.stock = stock;
		this.reacondicionado = reacondicionado;
		
	}
	
	//Metodos
	
	public int calcularGarantia() {
		
		
		switch (this.categoria.toUpperCase()) {
		
		case "CPU":
		case "GPU":
			this.meses = 36;
		    break;
		   
		case "RAM":
			this.meses = 60;
			break;
			
		case "PLACA":
			this.meses = 24;
			break;
		
		default:
			this.meses = 12;
			break;
	
		}
		
		if (this.reacondicionado) {
			this.meses = this.meses / 2;
		}
		
		return this.meses;
	}
		
	//====================================
	
	public double calcularPrecioFinal() {
		
		double precioFinal = this.precioBase;
		double descuento;
		if (this.reacondicionado) {
			descuento =  precioFinal * 0.2;
			precioFinal = precioFinal - descuento;
		}
		
		
		if (this.precioBase > 500) {
			descuento = precioFinal * 0.05;
			precioFinal = precioFinal - descuento;
			
		} else if (this.precioBase >=200 && this.precioBase <= 500) {
			descuento = precioFinal * 0.02;
			precioFinal = precioFinal - descuento;
			
		} else if (this.precioBase < 50) {
			precioFinal = precioFinal + 5;
			
		} //Ya no es necesario poner la condicion de entre 50 a 199.99 porque de todas formas no sufre cambios
		
		double calcularIva = precioFinal * 0.21;
		precioFinal = precioFinal + calcularIva;
		
		return precioFinal;
		
	}
	
	//====================================================
	
	public boolean procesarVenta(int cantidad) {
		
		if (cantidad <= 0) {
			System.out.println("Error, dato por debajo del minimo");
			return false;
		} else if(cantidad > this.stock) {
			System.out.println("Error stock insuficiente");
			return false;
		} else {
			
			
			this.stock = this.stock - cantidad;
			this.total = calcularPrecioFinal() * cantidad;
			System.out.println("Pedido correctamente procesado");
			
			if (this.stock <= 3) {
				System.out.println("Aviso: stock bajo del minimo");
			}
			
			return true;
		} 
		
        
	}
	
	
	//METODOS SOBREESCRITOS

	@Override
	public int hashCode() {
		return Objects.hash(categoria);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ComponentesPc other = (ComponentesPc) obj;
		return categoria.equals(other.categoria);
	}

	@Override
	public String toString() {
		return "INFORME FINAL:     " +
	           "\nCodigo Componente=" + this.codigoReferencia + 
	           "\nModelo= " + this.modelo + 
	           "\nCategoria=" + this.categoria +
			   "\nPrecioBase=" + this.precioBase + 
			   "\nStock=" + this.stock + 
			   "\nReacondicionado=" + this.reacondicionado +
			   "\nMeses Garantia=" + this.meses +
			   "\nTotal Iva=" + this.total;
	}

	
	
	//GETTERS AND SETTERS
	public String getCodigoReferencia() {
		return codigoReferencia;
	}

	public void setCodigoReferencia(String codigoReferencia) {
		this.codigoReferencia = codigoReferencia;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public double getPrecioBase() {
		return precioBase;
	}

	public void setPrecioBase(double precioBase) {
		this.precioBase = precioBase;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public boolean isReacondicionado() {
		return reacondicionado;
	}

	public void setReacondicionado(boolean reacondicionado) {
		this.reacondicionado = reacondicionado;
	}
	
	
	
	
	
	
	
	
	
	

	
	
	



		
		
		
	

		
		
	

}
