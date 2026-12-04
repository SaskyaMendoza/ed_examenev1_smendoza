package org.cuatrovientos.principal;
import java.util.Scanner;

import org.cuatrovientos.componentes.ComponentesPc;

public class Principal {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		ComponentesPc comp1 = new ComponentesPc("A2003","ModelB", "GPU", 100, 300, true);
		
		ComponentesPc comp2 = new ComponentesPc();
		
		System.out.println("Introduce el Codigo: ");
		String codigo = entrada.nextLine();
		comp2.setCodigoReferencia(codigo);
		
		System.out.println("Introduce el Modelo: ");
		String modelo = entrada.nextLine();
		comp2.setModelo(modelo);
		
		System.out.println("Introduce la categoria: ");
		String categoria = entrada.nextLine();
		comp2.setCategoria(categoria);
		
		System.out.println("Introduce el Precio Base: ");
		String texto = entrada.nextLine();
		double precioBase = Double.parseDouble(texto);
		comp2.setPrecioBase(precioBase);
		
		
		System.out.println("Introduce el stock: ");
		texto = entrada.nextLine();
		int stock = Integer.parseInt(texto);
		comp2.setStock(stock);
		
		System.out.println("Es reacondicionado? (true/false): ");
		String texto2 = entrada.nextLine();
		boolean reacondicionado = Boolean.parseBoolean(texto2);
		comp2.setReacondicionado(reacondicionado);
		
		
		System.out.println("FICHA COMPONENTE 1: "+ comp1.toString());
		System.out.println("FICHA COMPONENTE 2: " + comp2.toString());
		
		System.out.println("Equals");
	    System.out.println("¿Componente 1 es el mismo que Componente 2?: " + comp1.equals(comp2));
	  
	    
	    System.out.println("Cuantas unidades desea adquirir del componente 2?: ");
	    texto = entrada.nextLine();
	    int cantidad = Integer.parseInt(texto);
	    
	    
	    System.out.println(comp2.procesarVenta(cantidad));
	    
	    
	    entrada.close();


		
		
	
		
		
	}

}
