package readers;

public class ConcreteReaderCreator extends ReaderCreator {

	@Override
	public ReaderProduct factoryMethod() {
		return new ConcreteReaderProduct();
	}

}
