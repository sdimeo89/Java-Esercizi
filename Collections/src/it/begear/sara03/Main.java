package it.begear.sara03;

import java.util.HashMap;
import java.util.Map;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// HashMap
		
		// crea una rubrica telefonica
		
		Map<String, String> rubrica = new HashMap<>();
		
		rubrica.put("Sara", "3335264785");
		rubrica.put("Paolo", "3359264778");
		rubrica.put("Teresa", "3435264524");
		rubrica.put("Miriam", "3895264112");
		
		System.out.println(rubrica.get("Paolo"));
		System.out.println(rubrica.containsKey("Teresa")); // verifica se esiste elemento
		rubrica.remove("Miriam");
		System.out.println(rubrica);
		

	}

}
