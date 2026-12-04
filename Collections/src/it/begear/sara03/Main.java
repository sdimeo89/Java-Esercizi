package it.begear.sara03;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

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
		
		System.out.println("------------------");
		
		// TreeMap
		
		// crea studenti e voti
		
        Map<String, Integer> studenti = new TreeMap<>();

        studenti.put("Sara", 28);
        studenti.put("Marco", 24);
        studenti.put("Luca", 30);
        studenti.put("Anna", 27);
        studenti.put("Giulia", 25);

        System.out.println(studenti);

        studenti.put("Paolo", 26);
        
        System.out.println("------------------");
        
        System.out.println(studenti);

        System.out.println(studenti.get("Sara"));
        System.out.println(studenti.containsKey("Marco")); // verifica se esiste elemento

        studenti.remove("Luca");
        
        System.out.println(studenti);

        System.out.println(studenti.size()); // numero studenti


	}

}
