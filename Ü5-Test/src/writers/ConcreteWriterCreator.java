package writers;

public class ConcreteWriterCreator extends WriterCreator {

	@Override
	public WriterProduct factoryMethod(String typ) {
		switch (typ.toLowerCase()) {
		case "txt":
			return new ConcreteTxtWriterProduct();
		case "konsole":
			return new ConcreteKonsoleWriterProduct();
		default:
			throw new IllegalArgumentException("unbekannter typ: " + typ);
		}
	}

}
