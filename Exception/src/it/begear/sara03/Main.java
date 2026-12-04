package it.begear.sara03;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// throw

		int numero = -5;

		if (numero < 0) {
			throw new IllegalArgumentException("Il numero è negativo");
		}
		System.out.println("Numero valido");

	}

}
