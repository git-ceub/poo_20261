package aula4;

public class Principal {
	
	public static void main(String[] args) {
		
		Aluno a1 = new Aluno();
		a1.setNome("João");
		a1.setRa(123456);
		
		Aluno a2 = new Aluno();
		a2.setNome("Pedro");
		a2.setRa(555555);
		
		System.out.println(a1.getNome());
		System.out.println(a2.getNome());
		
	}

}
