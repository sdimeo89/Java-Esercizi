package it.begear.sara02;

import java.util.LinkedList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// LinkedList
		
		// crea lista della spesa
		
		List<String> spesa = new LinkedList<>();
		
		spesa.add("Pane");
		spesa.add("Uova");
		spesa.add("Formaggio");
		spesa.add("Acqua");
		
		spesa.addFirst("Latte"); // aggiungi elemento all'inizio
		spesa.addLast("Coca-cola"); // aggiungi elemento alla fine
		System.out.println(spesa.getFirst());
		System.out.println(spesa.getLast());
		
		System.out.println("-------------------");
		
		for (int i = 0; i < spesa.size(); i++) {
			System.out.println(spesa.get(i));
		}
		
		spesa.removeFirst(); // rimuovi elemento all'inizio
		spesa.removeLast(); // rimuovi elemento alla fine
		
		System.out.println("----------------------");
		
		for (int i = 0; i < spesa.size(); i++) {
			System.out.println(spesa.get(i));
		}

	}

}
