package business;

import java.io.*;
import java.util.ArrayList;

import readers.ConcreteReaderCreator;
import readers.ReaderCreator;
import readers.ReaderProduct;
import writers.ConcreteWriterCreator;
import writers.WriterCreator;
import writers.WriterProduct;

public class ArtikelModel {
	
//	private Artikel[] artikel = new Artikel[100];
//	private int anzahlArtikel;
	private ArrayList<Artikel> artikel = new ArrayList<Artikel>();
	

	public void leseArtikelAusCsvDatei() throws IOException{
		ReaderCreator readerCreator = new ConcreteReaderCreator();
		ReaderProduct reader = readerCreator.factoryMethod();
		
		this.artikel = reader.leseArtikel();
	}
	
	public void schreibeArtikelInTxtDatei() throws IOException{
		WriterCreator writerCreator = new ConcreteWriterCreator();
		WriterProduct writer = writerCreator.factoryMethod("txt");
		
		writer.schreibeArtikel(this.artikel);
	}
	
	public void schreibeArtikelInKonsole() throws IOException {
		WriterCreator writerCreator = new ConcreteWriterCreator();
		WriterProduct writer = writerCreator.factoryMethod("konsole");
		
		writer.schreibeArtikel(this.artikel);
	}

}
