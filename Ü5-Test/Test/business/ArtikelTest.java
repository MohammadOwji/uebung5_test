package business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import business.Artikel;

class ArtikelTest {

	private Artikel artikel;
	
	@BeforeEach
	void setUp() throws Exception {
		this.artikel = new Artikel(110, "Parkett", 100);
	}

	@AfterEach
	void tearDown() throws Exception {
		this.artikel = null;
	}

	@Test
	void test() {
		double ergebnis; 
		try {
			this.artikel.berechnePreisJeArtikel(-1);
			fail("Exception: 'Anzahl darf nicht negativ sein' fehlt.");
		} catch(Exception exc) {}
		
		try {
			this.artikel.berechnePreisJeArtikel(0);
			fail("Exception: 'Anzahl darf nicht 0 sein' fehlt.");
		} catch (Exception exc) {}
		
		ergebnis = this.artikel.berechnePreisJeArtikel(500);
		assertEquals(75.0, ergebnis, 0.001);
		
		ergebnis = this.artikel.berechnePreisJeArtikel(1000);
		assertEquals(60, ergebnis , 0.001);
		
		ergebnis = this.artikel.berechnePreisJeArtikel(600);
		assertEquals(72.0, ergebnis, 0.001);
		ergebnis = this.artikel.berechnePreisJeArtikel(1001);
		assertEquals(60.0, ergebnis, 0.001);

	}

}
