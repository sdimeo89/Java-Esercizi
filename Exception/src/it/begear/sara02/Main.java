package it.begear.sara02;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// unchecked exception e gestione con try catch

		try {
			double divisione = 10 / 0;
			System.out.println(divisione);
		} catch (ArithmeticException e) {
			System.out.println("Divisione per 0 impossibile");
		} finally {
			System.out.println("Programma eseguito");

		}

	}

}
