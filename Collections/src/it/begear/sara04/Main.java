package it.begear.sara04;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// HashSet

		// non ordina gli elementi

		// crea lista utenti

		Set<String> utenti = new HashSet<>();

		utenti.add("Sara");
		utenti.add("Marco");
		utenti.add("Luca");
		utenti.add("Sara");
		utenti.add("Anna");
		utenti.add("Marco");

		for (String utente : utenti) {
			System.out.println(utente); // Sara e Marco vengono stampati solo una volta
		}

		System.out.println(utenti.size());

		System.out.println(utenti.contains("Luca"));

		utenti.remove("Marco");

		utenti.add("Giulia");

		for (String utente : utenti) {
			System.out.println(utente);
		}

		System.out.println("----------------------------");

		// TreeSet

		// ordina gli elementi
		
		// crea lista codici

		Set<Integer> codici = new TreeSet<>();

		codici.add(45);
		codici.add(12);
		codici.add(78);
		codici.add(12);
		codici.add(3);
		codici.add(90);
		codici.add(20);
		codici.add(45); // 45 e 12 vengono stampati una sola volta

		for (Integer codice : codici) {
			System.out.println(codice);
		}

		System.out.println(codici.size());

		System.out.println(codici.contains(45));

		codici.add(15);
		codici.remove(78);
		
		System.out.println("-------------------------");

		for (Integer codice : codici) {
			System.out.println(codice);
		}
	}
}
