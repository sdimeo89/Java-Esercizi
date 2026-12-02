package it.begear.sara01;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// ArrayList
		
		// crea lista nomi
		
		List <String> nomi = new ArrayList<>();
		nomi.add("Sara");
		nomi.add("Luca");
		nomi.add("Teresa");
		nomi.add("Rino");
		nomi.add("Giovanni");
		
		for (int i = 0; i < nomi.size(); i++) {
			System.out.println(nomi.get(i));
		}
		
		System.out.println("------------");
		
		nomi.add("Filippo"); // aggiunta di nuovo elemento
		
		for (int i = 0; i < nomi.size(); i++) {
			System.out.println(nomi.get(i));
		}
		
		System.out.println("----------------");
		
		// crea lista numeri interi
		
		List<Integer> numeri = new ArrayList<>();
		
		numeri.add(10);
		numeri.add(20);
		numeri.add(30);
		numeri.add(40);
		numeri.add(50);
		
		for (Integer numero : numeri) {
			System.out.println(numero);
		}
		
		System.out.println("---------------");
		
		numeri.set(2, 35); // modifica elemento
		
		for (Integer numero: numeri) {
			System.out.println(numero);
		}
		
		System.out.println("--------------");
		
		numeri.remove(4); // rimuovi elemento
		
		for (Integer numero : numeri) {
			System.out.println(numero);
		}
		
		System.out.println("--------------");
		
		// crea lista di città
		
		List<String> citta = new ArrayList<>();
		
		citta.add("Napoli");
		citta.add("Roma");
		citta.add("Milano");
		citta.add("Torino");
		
		System.out.println(citta.contains("Napoli"));
		System.out.println(citta.contains("Palermo"));
		System.out.println(citta.indexOf("Roma"));
		
		if (citta.isEmpty()) {
			System.out.println("La lista è vuota");
		} else {
			System.out.println("La lista è piena");
		}
		
	}

}
