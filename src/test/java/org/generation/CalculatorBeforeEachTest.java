package org.generation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.*;

@DisplayName("Uso de Before Each")
public class CalculatorBeforeEachTest {
	
	Calculator cal; // variable global
	
	@DisplayName("Inicializar los objetos de Calculator")
	@BeforeEach // Se ejecuta antes de cada prueba (inicialización)
	void setUp() {
		cal = new Calculator();
	}
	
	@Test
	@DisplayName("Sumatoria de números enteros positivos")
	void addTest() {
		assertEquals(5, cal.add(3, 2), "Suma 3 y 2 debe ser 5");
		assertEquals(100, cal.add(30, 70), "Suma 30 y 70 debe ser 100");
		assertEquals(1_000_000, cal.add(500_000, 500_000), "Suma 500k y 500k  debe ser 1 millón");
	}
	
	@Test
	@DisplayName("Sumatoria de números de punto flotante positivos")
	void addDoubleTest() {
		assertEquals(5, cal.add(3.0, 2), "Suma 3 y 2 debe ser 5");
		assertEquals(.3, cal.add(.1, .2), 0.00001, ".1+.2 = .3 con delta de error");
	}
	
	@Test
	@DisplayName("Resta de números enteros")
	void substractTest() {
		assertEquals(-40, cal.subtract(30, 70), "Resta 30 - 70 debe ser -40");
		assertEquals(0, cal.subtract(500_000, 500_000), "Resta 500k - 500k debe ser 0");
	}

	@Test
	@DisplayName("División de números positivos")
	void divideTest() {
		assertEquals(10, cal.divide(100, 10), "División 100 / 10 debe ser 10");
		assertEquals(1, cal.divide(500_000, 500_000), "División 500k / 500k debe ser 1");
	}
	
	@DisplayName("División por cero")
	@Test
	void divisionZeroTest() {
		// assertEquals(0, cal.divide(100, 0), "División 100 / 10 debe ser 10");
		// assertThrows(ArithmeticException.class, () -> cal.divide(10, 0));
		assertThrows(IllegalArgumentException.class, () -> cal.divide(10, 0));
		
	}
}
