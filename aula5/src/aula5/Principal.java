package aula5;

public class Principal {
	
	public static void main(String[] args) {
		
		Livro l1 = new Livro();
		l1.setTitulo("Como ganhar uma corrida");
		l1.setAno(2002);
		l1.setAutor("Alan Prost");
		
		Biblioteca b1 = new Biblioteca();
		b1.setNome("Airton Senna");
		b1.setLivro(l1);
		
	}

}
