package it.begear.sara06;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// equals e hashCode
		
		Persona p1 = new Persona("Sara", 37);
		Persona p2 = new Persona("Sara", 37);
		
		System.out.println(p1 == p2); // false
		System.out.println(p1.equals(p2)); // con il metodo equals nella classe Persona i due oggetti sono uguali
		
		System.out.println("------------------");
		
		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode()); // con il metodo hashCode nella classe Persona i due codici hash sono uguali

	}

}
