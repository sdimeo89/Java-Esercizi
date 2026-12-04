package it.begear.sara04;

public class Main {
	
	// throws

	public static void controllaEta(int eta) throws IllegalArgumentException {
		if (eta < 18) {
			throw new IllegalArgumentException("Sei minorenne!");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			controllaEta(10);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("Operazione eseguita");
		}

	}

}
