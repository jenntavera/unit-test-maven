package org.generation;

public class Calculator {
	
	public int add(int a, int b) {
		return a + b;
	}
	
	public double add(double a, double b) {
		return a + b;
	}

	// Para evitar la pérdida de precisión se recomienda la clase BigDecimal
	
	
	// Método que haga la resta de dos números
	public int subtract(int a, int b) {
		return a - b;
	}
		
	
	// Método que realice la división de dos números
	public int divide(int a, int b) {
		if(b == 0) throw new IllegalArgumentException("No se puede dividir por 0");
		return a / b;
	}
}
