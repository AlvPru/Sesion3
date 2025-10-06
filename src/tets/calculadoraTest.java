package tets;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pck.Calculadora;

class CalculadoraTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.out.println("BeforeALL");
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		System.out.println("AfterAll");
	}

	@BeforeEach
	void setUp() throws Exception {
		System.out.println("Before each");
	}

	@AfterEach
	void tearDown() throws Exception {
		System.out.println("after each");
	}

	@Test
	void testSuma() {
		int valorEsperado = 10;
		int valorReal = Calculadora.suma(5, 5);
		assertEquals(valorEsperado, valorReal);
	}

	@Test
	void testResta() {
		int valorEsperado = 10;
		int valorReal = Calculadora.resta(20, 10);
		assertEquals(valorEsperado, valorReal);
	}

	@Test
	void testMultiplicacion() {
		int valorEsperado = 10;
		int valorReal = Calculadora.multiplicacion(5, 2);
		assertEquals(valorEsperado, valorReal);
	}

	@Test
	void testDivision() {
		int valorEsperado = 2;
		float valorReal = Calculadora.division(10, 5);
		assertEquals(valorEsperado, valorReal);
	}

	@Test
	void testDivisionCero() {
		int valorEsperado = -1;
		float valorReal = Calculadora.division(10, 0);
		assertEquals(valorEsperado, valorReal);
	}
}
