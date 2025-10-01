package org.generation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;

@DisplayName("Pruebas unitarias de la clase Calculator")
public class CalculatorTest {

	@Test
	@DisplayName("Sumatoria de números enteros positivos")
	void addTest() {
		Calculator cal = new Calculator();
		assertEquals(5, cal.add(3, 2), "Suma 3 y 2 debe ser 5");
		assertEquals(100, cal.add(30, 70), "Suma 30 y 70 debe ser 100");
		assertEquals(1_000_000, cal.add(500_000, 500_000), "Suma 500k y 500k  debe ser 1 millón");
	}

	@Test
	@DisplayName("Resta de números enteros")
	void substractTest() {
		Calculator cal = new Calculator();
		assertEquals(-40, cal.subtract(30, 70), "Resta 30 - 70 debe ser -40");
		assertEquals(0, cal.subtract(500_000, 500_000), "Resta 500k - 500k debe ser 0");
	}

	@Test
	@DisplayName("División de números enteros")
	void divideTest() {
		Calculator cal = new Calculator();
		assertEquals(10, cal.divide(100, 10), "División 100 / 10 debe ser 10");
		assertEquals(1, cal.divide(500_000, 500_000), "División 500k / 500k debe ser 1");
	}
}
