package aula6;

import java.util.ArrayList;

public class Principal {
	
	public static void main(String[] args) {
		
		// Criando o objeto Lista
		ArrayList<String> carros = new ArrayList<String>();
		
		// Adicionando na lista
		carros.add("Uno");
		carros.add("Fusca");
		carros.add("Hilux");
		carros.add("Pulse");
		carros.add("Civic");
		carros.add("Up");
		carros.add("Gol");
		
		
		System.out.println(carros);
		
		// Acessando um elemento da lista
		System.out.println(carros.get(1));
		
		// Removendo elemento da lista
		carros.remove(1);
		System.out.println(carros);
		
		// Atualizando um valor da lista
		carros.set(1, "Silverado");
		System.out.println(carros);
		
		// Tamanho da lista
		System.out.println(carros.size());
		
		// Percorrendo a lista inteira
		for (String carro : carros) {
			System.out.println(carro);
		}
		
	}

}
