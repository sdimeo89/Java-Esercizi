package it.begear.sara05;

import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// stampa numeri maggiori di 10

		List<Integer> numeri = List.of(5, 12, 8, 20, 3, 15, 10);

		numeri.stream().filter(n -> n > 10).forEach(n -> System.out.println(n));
		
		// stampa numeri pari
		
		System.out.println("---------------------");
		
		List<Integer> numeri2 = List.of(5, 12, 8, 20, 3, 15, 10);

		numeri2.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.println(n));
	}
}
