package it.begear.sara06;

import java.util.Objects;

public class Persona {
	
	String nome;
	int eta;
	
	public Persona(String nome, int eta) {
		this.nome = nome;
		this.eta = eta;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(eta), nome);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return eta == other.eta && Objects.equals(nome, other.nome);
	}
	
	

}
